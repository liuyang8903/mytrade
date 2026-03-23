package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import android.content.res.AssetManager;
import defpackage.c81;
import defpackage.ji2;
import java.io.File;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.MailAddress;
import net.metaquotes.metatrader4.types.MailMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class TerminalMail extends TerminalObject {
    public TerminalMail(Context context) {
        super(context);
    }

    private native boolean mailBaseInitialize(String str, long j, String str2, AssetManager assetManager);

    private native void mailBaseShutdown();

    @Override // net.metaquotes.metatrader4.terminal.TerminalNews, net.metaquotes.metatrader4.terminal.TerminalAccounts, net.metaquotes.metatrader4.terminal.TerminalServers
    public void B(Context context) {
        super.B(context);
        U();
        mailBaseShutdown();
    }

    @Override // net.metaquotes.metatrader4.terminal.TerminalTrade, net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalAccounts
    public boolean D(String str, long j) {
        if (!super.D(str, j)) {
            return false;
        }
        StringBuilder m = ji2.m(str, j);
        if (m != null) {
            ji2.b(new File(m.toString()));
        }
        mailBaseShutdown();
        return true;
    }

    public native MailAddress mailAddressGet(int i);

    public native int mailAddressTotal();

    public native boolean mailDelete(long j);

    public native void mailDeleteAll();

    public native MailMessage mailGetById(long j);

    public native boolean mailIsMailEnabled();

    public native boolean mailSend(long j, MQString mQString, String str, MQString mQString2, int i);

    public native boolean mailSetReaded(long j);

    public native int mailTotal();

    public native int mailUnreadCount();

    public native MailMessage mailViewGet(int i);

    public native Object mailViewGetText(long j);

    @Override // net.metaquotes.metatrader4.terminal.TerminalNews, net.metaquotes.metatrader4.terminal.TerminalHistory, net.metaquotes.metatrader4.terminal.TerminalTrade, net.metaquotes.metatrader4.terminal.TerminalSelected, net.metaquotes.metatrader4.terminal.TerminalSymbols, net.metaquotes.metatrader4.terminal.TerminalNetwork
    public boolean s(String str, long j) {
        StringBuilder l;
        if (!super.s(str, j) || (l = ji2.l(str)) == null) {
            return false;
        }
        l.append(j);
        l.append(".dat");
        String sb = l.toString();
        String i = c81.i();
        Context context = TerminalNative._sAppContext;
        return mailBaseInitialize(sb, j, i, context == null ? null : context.getAssets());
    }
}
