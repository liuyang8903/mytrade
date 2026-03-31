package net.metaquotes.metatrader4.ui.mail;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import defpackage.c03;
import defpackage.df1;
import defpackage.e11;
import defpackage.jg2;
import defpackage.ml1;
import defpackage.u20;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.metatrader4.types.MailMessage;
import net.metaquotes.metatrader4.types.TradeInfoRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MailFragment extends net.metaquotes.metatrader4.ui.mail.a implements Runnable {
    private static final SimpleDateFormat O0 = new SimpleDateFormat("dd MMM yyyy, HH:mm");
    private Thread J0;
    private final df1 K0;
    private WebView L0;
    private long M0;
    jg2 N0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Runnable {
        final /* synthetic */ net.metaquotes.metatrader4.terminal.a m;
        final /* synthetic */ long n;
        final /* synthetic */ WebView o;
        final /* synthetic */ String p;
        final /* synthetic */ String q;
        final /* synthetic */ String r;

        a(net.metaquotes.metatrader4.terminal.a aVar, long j, WebView webView, String str, String str2, String str3) {
            this.m = aVar;
            this.n = j;
            this.o = webView;
            this.p = str;
            this.q = str2;
            this.r = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.m.mailSetReaded(this.n);
            this.o.clearCache(true);
            String str = this.p;
            if (str == null || str.isEmpty()) {
                return;
            }
            this.o.loadDataWithBaseURL("file://" + this.q, this.p, this.r, "utf-8", null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private class b extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str == null) {
                return false;
            }
            try {
                MailFragment.this.f2(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            } catch (ActivityNotFoundException | IllegalStateException e) {
                Journal.add("Android", "Unable to open browser: " + e);
                return true;
            }
        }

        private b() {
        }
    }

    public MailFragment() {
        super(2);
        this.J0 = null;
        this.K0 = new df1();
        O0.setTimeZone(TimeZone.getTimeZone("UTC"));
        if (ml1.j()) {
            Z1(true);
        }
    }

    private static String J2(Context context) {
        File cacheDir;
        if (context == null || (cacheDir = context.getCacheDir()) == null) {
            return null;
        }
        String str = cacheDir.getPath() + "/html/";
        File file = new File(str);
        file.deleteOnExit();
        if (file.exists() || file.mkdir()) {
            return str;
        }
        return null;
    }

    private void K2(WebView webView, long j) {
        String J2;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        FragmentActivity H = H();
        if (r0 == null) {
            return;
        }
        Object mailViewGetText = r0.mailViewGetText(j);
        String obj = mailViewGetText == null ? null : mailViewGetText.toString();
        if (mailViewGetText instanceof MQString) {
            ((MQString) mailViewGetText).e();
        }
        if (obj == null) {
            return;
        }
        String I2 = I2(obj);
        if (webView == null) {
            return;
        }
        if (I2.regionMatches(true, 0, "<html", 0, 5) || I2.regionMatches(true, 0, "<!DOCTYPE html", 0, 14)) {
            J2 = J2(H);
        } else if (I2.contains("MIME-Version:") && I2.contains("Content-Type:")) {
            J2 = J2(H);
            I2 = this.K0.j(I2, J2);
        } else {
            J2 = J2(H);
            I2 = "<HTML><HEAD></HEAD><BODY><BLOCKQUOTE dir=ltr style=\"PADDING-RIGHT: 0px; PADDING-LEFT: 5px; MARGIN-LEFT: 5px; BORDER-LEFT: #000000 2px solid; MARGIN-RIGHT: 0px\">\n</BLOCKQUOTE>\n<DIV>" + I2 + "</DIV>\n</BODY></HTML>";
        }
        String str = J2;
        if (H == null) {
            return;
        }
        try {
            I2 = e11.c(I2);
        } catch (Exception e) {
            ExceptionHandler.d(e);
        }
        H.runOnUiThread(new a(r0, j, webView, I2, str, "text/html"));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    String I2(String str) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        String[] strArr = {"#WL_COMPANY#", "#WL_LINK#", "#WL_EMAIL#", "#WL_PHONE#", "#WL_ADDRESS#", "#WL_PROGRAM#", "#LOGIN#", "#CURRENCY#", "#USERNAME#", "#BALANCE#", "#CREDIT#", "#EQUITY#", "#MARGIN#", "#MARGIN_FREE#", "#MARGIN_LEVEL#"};
        if (str == null || r0 == null) {
            return null;
        }
        AccountRecord accountsGet = r0.accountsGet(r0.h());
        TradeInfoRecord tradeInfoRecord = new TradeInfoRecord();
        r0.tradeGetInfo(tradeInfoRecord);
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            int length = str.length();
            int indexOf = str.indexOf(35, i);
            char c = 65535;
            if (indexOf == -1) {
                if (i == 0) {
                    return str;
                }
                sb.append(str.substring(i));
                return sb.toString();
            }
            int i2 = -1;
            for (int i3 = 0; i3 < 15; i3++) {
                String str2 = strArr[i3];
                if (str.regionMatches(indexOf, str2, 0, str2.length())) {
                    length = indexOf;
                    i2 = i3;
                }
            }
            if (i2 == -1) {
                int i4 = indexOf + 1;
                sb.append(str.substring(i, i4));
                i = i4;
            } else {
                String str3 = strArr[i2];
                str3.getClass();
                switch (str3.hashCode()) {
                    case -1869029710:
                        if (str3.equals("#MARGIN#")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1679531321:
                        if (str3.equals("#CREDIT#")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1146119154:
                        if (str3.equals("#WL_EMAIL#")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1046148131:
                        if (str3.equals("#LOGIN#")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -835394436:
                        if (str3.equals("#WL_PHONE#")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -307708254:
                        if (str3.equals("#WL_LINK#")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 21400074:
                        if (str3.equals("#BALANCE#")) {
                            c = 6;
                            break;
                        }
                        break;
                    case 81782907:
                        if (str3.equals("#EQUITY#")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 406254838:
                        if (str3.equals("#WL_ADDRESS#")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 430587309:
                        if (str3.equals("#MARGIN_LEVEL#")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 556407114:
                        if (str3.equals("#USERNAME#")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 623887462:
                        if (str3.equals("#WL_PROGRAM#")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 861182319:
                        if (str3.equals("#CURRENCY#")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1025205645:
                        if (str3.equals("#WL_COMPANY#")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 2086929673:
                        if (str3.equals("#MARGIN_FREE#")) {
                            c = 14;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        sb.append(str.substring(i, length));
                        c03.k(sb, tradeInfoRecord.c, tradeInfoRecord.a);
                        break;
                    case 1:
                        sb.append(str.substring(i, length));
                        c03.k(sb, tradeInfoRecord.h, tradeInfoRecord.a);
                        break;
                    case 2:
                    case 4:
                    case 5:
                    case '\b':
                        sb.append(str.substring(i, length));
                        sb.append(strArr[i2]);
                        break;
                    case 3:
                        sb.append(str.substring(i, length));
                        sb.append(r0.h());
                        break;
                    case 6:
                        sb.append(str.substring(i, length));
                        c03.k(sb, tradeInfoRecord.b, tradeInfoRecord.a);
                        break;
                    case 7:
                        sb.append(str.substring(i, length));
                        c03.k(sb, tradeInfoRecord.g, tradeInfoRecord.a);
                        break;
                    case '\t':
                        sb.append(str.substring(i, length));
                        c03.k(sb, tradeInfoRecord.e, tradeInfoRecord.a);
                        break;
                    case '\n':
                        sb.append(str.substring(i, length));
                        sb.append(accountsGet != null ? accountsGet.m : "");
                        break;
                    case 11:
                        sb.append(str.substring(i, length));
                        sb.append("MetaTrader 4 for Android");
                        break;
                    case '\f':
                        sb.append(str.substring(i, length));
                        sb.append(accountsGet != null ? accountsGet.u : "");
                        break;
                    case '\r':
                        sb.append(str.substring(i, length));
                        sb.append(accountsGet != null ? accountsGet.t : "");
                        break;
                    case 14:
                        sb.append(str.substring(i, length));
                        c03.k(sb, tradeInfoRecord.d, tradeInfoRecord.a);
                        break;
                }
                i = strArr[i2].length() + length;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_mail, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.menu_mail_send) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("ParentId", this.M0);
        this.N0.d(ml1.j() ? R.id.content_right : R.id.content, R.id.nav_send_mail, bundle);
        return true;
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        MailMessage mailGetById = r0 == null ? null : r0.mailGetById(this.M0);
        if (mailGetById != null) {
            B2(mailGetById.b);
        }
        D2();
        Thread thread = new Thread(this);
        this.J0 = thread;
        thread.start();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Thread thread = this.J0;
        if (thread != null) {
            thread.interrupt();
            try {
                this.J0.join();
            } catch (InterruptedException unused) {
            }
            this.J0 = null;
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        Bundle L = L();
        if (L == null) {
            return;
        }
        long j = L.getLong("MailId", -1L);
        this.M0 = j;
        if (j == -1) {
            return;
        }
        WebView webView = (WebView) view.findViewById(R.id.content);
        this.L0 = webView;
        webView.setWebViewClient(new b());
        net.metaquotes.metatrader4.ui.a.l(this.L0).c().a();
    }

    @Override // defpackage.oc
    protected boolean p2() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        K2(this.L0, this.M0);
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        boolean z = false;
        MenuItem add = menu.add(0, R.id.menu_mail_send, 0, R.string.mail_reply);
        add.setIcon(new u20(N()).d(R.drawable.ic_mail_reply));
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null && r0.mailIsMailEnabled()) {
            z = true;
        }
        add.setEnabled(z);
        add.setShowAsAction(2);
    }
}
