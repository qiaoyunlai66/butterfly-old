/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.joe.qiao.dataaccess.search;

/**
 * @author Joe Qiao<qiaoyunlai66@gmail.com>
 * @Date 23/04/2018.
 */
public class ComboCriteria extends Criteria implements java.io.Serializable {
    private static final long serialVersionUID = -6758010789466650304L;
    private Criteria left;
    private Criteria right;
    private Conjunction conjunction;

    public ComboCriteria(Criteria left, Conjunction conjunction, Criteria right) {
        this.left = left;
        this.right = right;
        this.conjunction = conjunction;
    }

    public Criteria getLeft() {
        return left;
    }

    public Criteria getRight() {
        return right;
    }

    public Conjunction getConjunction() {
        return conjunction;
    }

    public String toQueryString(String entityName) {
        if(left == null && right == null)return "";
        if(left == null)return right.toQueryString(entityName);
        if(right == null)return left.toQueryString(entityName);
        
        String leftCondi = null;
        if (left.toQueryString(entityName)!=null && left.toQueryString(entityName).length() > 0)
        {
        	leftCondi = left.toQueryString(entityName);
        }
        
        String rightCondi = null;
        if (right.toQueryString(entityName)!=null && right.toQueryString(entityName).length() > 0)
        {
        	rightCondi = right.toQueryString(entityName);
        }
        
        
        if (leftCondi!=null && rightCondi!=null)
        {
        	
        	return "((" + leftCondi + ") " + conjunction + " (" + rightCondi + "))";
        }
        else if (leftCondi!=null )
        {
        	return leftCondi;
        }
        else if (rightCondi!=null)
        {
        	return rightCondi;
        }
        return "";
    }

}
