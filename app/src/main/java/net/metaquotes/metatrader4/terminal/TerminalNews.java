package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.ji2;
import java.util.List;
import net.metaquotes.metatrader4.types.NewsCategory;
import net.metaquotes.metatrader4.types.NewsMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TerminalNews extends TerminalHistory {
    public TerminalNews(Context context) {
        super(context);
    }

    private native boolean newsBaseInitialize(String str);

    @Override // net.metaquotes.metatrader4.terminal.TerminalAccounts, net.metaquotes.metatrader4.terminal.TerminalServers
    public void B(Context context) {
        super.B(context);
        newsBaseShutdown();
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalTrade, net.metaquotes.metatrader4.terminal.TerminalSelected
    public void J() {
        super.J();
        newsSave();
    }

    public native boolean newsAddToFavorites(long j);

    protected native void newsBaseShutdown();

    public native boolean newsBodyGet(long j);

    public native Object newsBodyGetText(long j);

    public native boolean newsDelete(long j);

    public native void newsDeleteAll();

    public native int newsFavoritesCount();

    public final native boolean newsGetByCategoriesOrFavorites(int i, List<NewsMessage> list);

    public final native boolean newsGetCategories(int i, List<NewsCategory> list);

    public native boolean newsNeedFavorites();

    public native boolean newsRemoveFromFavorites(long j);

    public native boolean newsSave();

    public native boolean newsSetCategories(List<NewsCategory> list);

    public native void newsShowFavorites(boolean z);

    public final native int newsTotal();

    @Override // net.metaquotes.metatrader4.terminal.TerminalHistory, net.metaquotes.metatrader4.terminal.TerminalTrade, net.metaquotes.metatrader4.terminal.TerminalSelected, net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean s(String str, long j) {
        StringBuilder n;
        if (!super.s(str, j) || (n = ji2.n(str)) == null) {
            return false;
        }
        n.append(j);
        n.append(".dat");
        return newsBaseInitialize(n.toString());
    }

    public native void setReaded(long j);
}
