package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import android.content.res.AssetManager;
import defpackage.eu2;
import defpackage.fd1;
import java.io.File;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.MailAddress;
import net.metaquotes.metatrader4.types.MailMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        StringBuilder l = eu2.l(str, j);
        if (l != null) {
            eu2.b(new File(l.toString()));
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
        StringBuilder k;
        if (!super.s(str, j) || (k = eu2.k(str)) == null) {
            return false;
        }
        k.append(j);
        k.append(".dat");
        String sb = k.toString();
        String i = fd1.i();
        Context context = TerminalNative._sAppContext;
        return mailBaseInitialize(sb, j, i, context == null ? null : context.getAssets());
    }
}
