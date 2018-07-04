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

package com.joe.qiao.drreports.reports;

import com.joe.qiao.domain.fileparser.FileReaderHelper;
import net.sf.dynamicreports.jasper.builder.export.JasperPdfExporterBuilder;
import net.sf.dynamicreports.report.constant.*;
import net.sf.dynamicreports.report.exception.DRException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.renderers.Renderable;
import net.sf.jasperreports.renderers.SimpleDataRenderer;

import java.io.File;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;
import static net.sf.dynamicreports.report.constant.ComponentPositionType.FIX_RELATIVE_TO_TOP;

/**
 * @author Ricardo Mariaca (r.mariaca@dynamicreports.org)
 */
public class SvgRendererReport {
    JasperPdfExporterBuilder pdfExporter = export.pdfExporter("/stackoverflow/material/customize/test.pdf");

    String path = "/Users/qiaoyunlai/stackoverflow/project/butterfly/resources/material/customize-report/svgjson/template-file/svg.xml";

	public SvgRendererReport() {
		build();
	}

	private void build() {
		try {
			//Renderable image = new SimpleDataRenderer(JRLoader.loadBytes(Templates.class.getResource("images/map.svg")), null);
            Renderable image = new SimpleDataRenderer(JRLoader.loadBytes(new File(path)), null);

			report()
			  .setTemplate(Templates.reportTemplate)
			  .setPageFormat(PageType.A4, PageOrientation.PORTRAIT)
			  .title(
			  	Templates.createTitleComponent("SvgRenderer"),
                      cmp.verticalGap(520),
                      cmp.horizontalList().add(cmp.filler()).add(
                      cmp.verticalList().
                              add(cmp.text("xzxc").setHorizontalTextAlignment(HorizontalTextAlignment.CENTER))
                              .add(cmp.verticalGap(20))
                              .add(cmp.image(image).addProperty("text","testsdd").setWidth(200).setHeight(200).setStyle(stl.style(stl.pen1Point()))
                              )
                      )
//                      cmp.image(image).setImageScale(ImageScale.FILL).setStyle(stl.style(stl.pen1Point())),
//                      cmp.image(image).setImageScale(ImageScale.RETAIN_SHAPE).setStyle(stl.style(stl.pen1Point())),
//                      cmp.image(image).setImageScale(ImageScale.REAL_SIZE).setStyle(stl.style(stl.pen1Point())),
//                      cmp.image(image).setImageScale(ImageScale.REAL_HEIGHT).setStyle(stl.style(stl.pen1Point()))
              ).setTitleSplitType(SplitType.IMMEDIATE)
			  //.show();
            .toPdf(pdfExporter);
		} catch (DRException e) {
			e.printStackTrace();
		} catch (JRException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		new SvgRendererReport();
	}
}