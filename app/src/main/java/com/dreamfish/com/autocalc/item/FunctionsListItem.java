/*
 * @author: YuZhangWang
 * @date: 2022-02-13 17:36:39
 * @link: https://yuzhang.wang/
 */

package com.dreamfish.com.autocalc.item;

public class FunctionsListItem
{
    public String title;
    public String explain;
    public boolean isHeader;

    public FunctionsListItem(String title, String explain)
    {
        this.title = title;
        this.explain = explain;
    }

    public FunctionsListItem(String title)
    {
        this.title = title;
        this.isHeader = true;
    }
}
