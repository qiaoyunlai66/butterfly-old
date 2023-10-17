/**
 * DynamicReports - Free Java reporting library for creating reports dynamically
 *
 * Copyright (C) 2010 - 2016 Ricardo Mariaca
 * http://www.dynamicreports.org
 *
 * This file is part of DynamicReports.
 *
 * DynamicReports is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * DynamicReports is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with DynamicReports. If not, see <http://www.gnu.org/licenses/>.
 */

package com.drreports.reports;

import com.drreports.global.JRBeanCollectionPaginationDataSource;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.framework.logging.PhLogger;
import com.helper.JSONHelper;
import com.json.deserialize.IgnoreDeserializer;
import com.json.serialize.DataSourceSerializer;
import com.json.serialize.TextColumnSerializer;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.jasperreports.engine.JRDataSource;

import java.util.ArrayList;
import java.util.List;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

/**
 * @author Joe Qiao
 */
public class DataSortReport {

    public final TextColumnBuilder<Integer> ROWNUMBERCOLUMN = col.reportRowNumberColumn("Rank").setFixedWidth(30);

	private static final PhLogger logger = PhLogger.getLogger(TextColumnSerializer.class);

	public DataSortReport() {
		build();
	}

	private void build() {

		TextColumnBuilder[] columns = { ROWNUMBERCOLUMN,
				col.column("Item",      "item",     type.stringType()),
				col.column("Quantity",  "quantity", type.integerType()).setPattern("########0"),
				col.column("Comments",  "comments", type.listType()).setPattern("########0")};
		JRDataSource jrDataSource = createDataSource();

		try {

			System.out.println(JSONHelper.toJackjson(new TableData(columns,jrDataSource)));

		} catch (Exception e) {
			logger.logCommonError(e);
		}

	}

  private JRDataSource createDataSource() {
  	List<ReportData> datasource = new ArrayList<ReportData>();

  	ReportData data = new ReportData();
  	List<String> comments = new ArrayList<String>();
  	comments.add("comment1");
  	comments.add("comment2");
  	comments.add("comment3");
  	data.setItem("Book");
  	data.setQuantity(new Integer(10));
  	data.setComments(comments);
  	datasource.add(data);

  	data = new ReportData();
  	comments = new ArrayList<String>();
  	comments.add("comment1");
  	comments.add("comment2");
  	data.setItem("Notebook");
  	data.setQuantity(new Integer(20));
  	data.setComments(comments);
  	datasource.add(data);

      data = new ReportData();
      comments = new ArrayList<String>();
      comments.add("comment3");
      comments.add("comment4");
      data.setItem("Notebook2");
      data.setQuantity(new Integer(300000000));
      data.setComments(comments);
      datasource.add(data);

      data = new ReportData();
      comments = new ArrayList<String>();
      comments.add("comment4");
      comments.add("comment5");
      data.setItem("Notebook3");
      data.setQuantity(new Integer(40));
      data.setComments(comments);
      datasource.add(data);

      return new JRBeanCollectionPaginationDataSource(datasource,2,10);
     // return new JRBeanCollectionDataSource(datasource);
	}

	public class ReportData {
		private String item;
		private Integer quantity;
		private List<String> comments;

		public String getItem() {
			return item;
		}

		public void setItem(String item) {
			this.item = item;
		}

		public Integer getQuantity() {
			return quantity;
		}

		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}

		public List<String> getComments() {
			return comments;
		}

		public void setComments(List<String> comments) {
			this.comments = comments;
		}
	}

	public static class TableData{

		@JsonSerialize(using = TextColumnSerializer.class)
		@JsonDeserialize(using = IgnoreDeserializer.class)
		TextColumnBuilder[] headers;

		@JsonSerialize(using = DataSourceSerializer.class)
		@JsonDeserialize(using = IgnoreDeserializer.class)
		JRDataSource dataSource;

		public TableData(TextColumnBuilder[] headers, JRDataSource dataSource) {
			this.headers = headers;
			this.dataSource = dataSource;
		}

		public TableData(){}

		public TextColumnBuilder[] getHeaders() {
			return headers;
		}

		public void setHeaders(TextColumnBuilder[] headers) {
			this.headers = headers;
		}

		public JRDataSource getDataSource() {
			return dataSource;
		}

		public void setDataSource(JRDataSource dataSource) {
			this.dataSource = dataSource;
		}
	}

	public static void main(String[] args) {
		new DataSortReport();
	}
}