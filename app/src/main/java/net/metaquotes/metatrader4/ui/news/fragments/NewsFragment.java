package net.metaquotes.metatrader4.ui.news.fragments;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.FragmentActivity;
import defpackage.d82;
import defpackage.df1;
import defpackage.e11;
import defpackage.fd1;
import defpackage.fu1;
import defpackage.jg2;
import defpackage.ml1;
import defpackage.u20;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.HashSet;
import java.util.TimeZone;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.types.NewsMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class NewsFragment extends net.metaquotes.metatrader4.ui.news.fragments.b {
    private static String U0;
    private NewsMessage J0;
    private final df1 K0;
    private int L0;
    private WebView M0;
    private boolean N0;
    private long O0;
    private Thread P0;
    private fu1 Q0;
    private boolean R0;
    jg2 S0;
    private d82 T0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            if (r0 == null || NewsFragment.this.J0 == null) {
                return;
            }
            NewsFragment newsFragment = NewsFragment.this;
            newsFragment.R2(r0.newsBodyGetText(newsFragment.J0.a));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends WebViewClient {
        b() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str == null) {
                return false;
            }
            try {
                NewsFragment.this.f2(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                return true;
            } catch (ActivityNotFoundException | IllegalStateException e) {
                Journal.add("Android", "Unable to open browser: " + e);
                return true;
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements Runnable {
        final /* synthetic */ Context m;
        final /* synthetic */ String n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements Runnable {
            final /* synthetic */ String m;
            final /* synthetic */ String n;

            a(String str, String str2) {
                this.m = str;
                this.n = str2;
            }

            @Override // java.lang.Runnable
            public void run() {
                NewsFragment.this.M0.clearCache(true);
                String str = this.m;
                if (str == null || str.isEmpty()) {
                    NewsFragment.this.X2(false);
                    return;
                }
                NewsFragment.this.M0.loadDataWithBaseURL("file://" + this.n, this.m, "text/html; " + NewsFragment.this.K0.g(), NewsFragment.this.K0.g(), null);
            }
        }

        c(Context context, String str) {
            this.m = context;
            this.n = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String P2 = NewsFragment.P2(this.m);
            String j = NewsFragment.this.K0.j(this.n, P2);
            FragmentActivity H = NewsFragment.this.H();
            if (H == null) {
                return;
            }
            H.runOnUiThread(new a(j, P2));
        }
    }

    public NewsFragment() {
        super(2);
        this.J0 = null;
        this.K0 = new df1();
        this.L0 = -1;
        this.M0 = null;
        this.N0 = false;
        this.O0 = 0L;
        this.P0 = null;
        this.R0 = false;
        this.T0 = new a();
    }

    private void O2() {
        fu1 fu1Var;
        this.J0.f = this.R0;
        if (net.metaquotes.metatrader4.terminal.a.r0() == null || (fu1Var = this.Q0) == null) {
            return;
        }
        fu1Var.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String P2(Context context) {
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

    private String Q2() {
        Resources resources;
        InputStream openRawResource;
        String str = U0;
        if (str != null) {
            return str;
        }
        FragmentActivity H = H();
        if (H == null || (resources = H.getResources()) == null || (openRawResource = resources.openRawResource(R.raw.news_header)) == null) {
            return "";
        }
        char[] cArr = new char[2048];
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(openRawResource, "UTF-8");
            StringBuilder sb = new StringBuilder();
            while (true) {
                int read = inputStreamReader.read(cArr);
                if (read < 0) {
                    break;
                }
                sb.append(cArr, 0, read);
            }
            U0 = sb.toString();
        } catch (IOException unused) {
            U0 = null;
        }
        String str2 = U0;
        return str2 == null ? "" : str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2(Object obj) {
        if (obj == null) {
            return;
        }
        S2(obj.toString());
        if (obj instanceof MQString) {
            ((MQString) obj).e();
        }
    }

    private void S2(String str) {
        if (str == null || this.M0 == null || this.N0) {
            return;
        }
        if (str.isEmpty()) {
            X2(false);
            return;
        }
        String replace = str.replace("\ufeff", "");
        Thread thread = this.P0;
        if (thread != null) {
            thread.interrupt();
            try {
                this.P0.join();
            } catch (InterruptedException unused) {
            }
        }
        this.N0 = true;
        if (replace.regionMatches(true, 0, "<html", 0, 5) || replace.regionMatches(true, 0, "<!DOCTYPE html", 0, 14)) {
            T2(R1(), replace);
        } else if (replace.contains("MIME-Version:") && replace.contains("Content-Type:")) {
            U2(R1(), replace);
        } else {
            V2(replace);
        }
    }

    private void T2(Context context, String str) {
        try {
            str = e11.c(str);
        } catch (Exception e) {
            ExceptionHandler.d(e);
        }
        String str2 = str;
        String P2 = P2(H());
        this.M0.clearCache(true);
        this.M0.loadDataWithBaseURL("file://" + P2, str2, "text/html; " + this.K0.g(), this.K0.g(), null);
    }

    private void U2(Context context, String str) {
        Thread thread = new Thread(new c(context, str));
        this.P0 = thread;
        thread.start();
    }

    private void V2(String str) {
        String P2 = P2(H());
        this.M0.clearCache(true);
        this.M0.loadDataWithBaseURL("file://" + P2, str, "text/txt; " + this.K0.g(), this.K0.g(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(boolean z) {
        Resources i0;
        String str = "";
        String Q2 = Q2();
        String P2 = P2(H());
        NewsMessage newsMessage = this.J0;
        if (newsMessage == null || Q2 == null) {
            return;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMMM yyyy, HH:mm", fd1.h(newsMessage.g));
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            String format = simpleDateFormat.format(Long.valueOf(this.J0.d));
            if (format != null) {
                str = format;
            }
        } catch (IllegalArgumentException unused) {
        }
        if (H() == null || (i0 = i0()) == null) {
            return;
        }
        String str2 = "<p align=\"center\">" + i0.getString(R.string.news_loading) + "</p>";
        String replace = Q2.replace("<!--DATE-->", str).replace("<!--TITLE-->", this.J0.c);
        if (z) {
            replace = replace.replace("<!--CONTENT-->", str2);
        }
        this.M0.clearCache(true);
        this.M0.loadDataWithBaseURL("file://" + P2, replace, "text/html; " + this.K0.g(), this.K0.g(), null);
    }

    private void Y2() {
        net.metaquotes.metatrader4.terminal.a r0;
        if (this.J0 == null || i0() == null || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        r0.setReaded(this.J0.a);
        if (ml1.j()) {
            B2(this.J0.c);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.N0 = false;
        return layoutInflater.inflate(R.layout.fragment_news, viewGroup, false);
    }

    public void W2(int i) {
        fu1 fu1Var;
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null || (fu1Var = this.Q0) == null || i < 0 || i >= fu1Var.getCount()) {
            return;
        }
        this.L0 = i;
        NewsMessage newsMessage = (NewsMessage) this.Q0.getItem(i);
        this.J0 = newsMessage;
        if (newsMessage != null) {
            long j = newsMessage.a;
            if (j != this.O0) {
                Object newsBodyGetText = r0.newsBodyGetText(j);
                if (newsBodyGetText != null) {
                    this.N0 = false;
                    Y2();
                    R2(newsBodyGetText);
                } else {
                    r0.newsBodyGet(this.J0.a);
                    this.N0 = false;
                    X2(true);
                    Y2();
                }
                NewsMessage newsMessage2 = this.J0;
                this.O0 = newsMessage2.a;
                this.R0 = newsMessage2.f;
            }
        }
        if (H() != null) {
            v2();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        net.metaquotes.metatrader4.terminal.a r0;
        if (menuItem == null || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return false;
        }
        switch (menuItem.getItemId()) {
            case R.id.menu_news_favorites /* 2131362578 */:
                NewsMessage newsMessage = this.J0;
                if (newsMessage != null) {
                    if (this.R0) {
                        r0.newsRemoveFromFavorites(newsMessage.a);
                    } else {
                        r0.newsAddToFavorites(newsMessage.a);
                    }
                    this.R0 = !this.R0;
                    O2();
                    v2();
                    break;
                }
                break;
            case R.id.menu_next_news /* 2131362579 */:
                int i = this.L0;
                if (i > 0) {
                    W2(i - 1);
                    break;
                }
                break;
            case R.id.menu_previous_news /* 2131362584 */:
                if (r0.newsNeedFavorites() && !this.R0) {
                    this.L0--;
                }
                fu1 fu1Var = this.Q0;
                if (fu1Var != null && this.L0 + 1 < fu1Var.getCount()) {
                    W2(this.L0 + 1);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        WebView webView = this.M0;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        WebView webView = this.M0;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        NewsMessage newsMessage;
        super.l1();
        A2(R.string.menu_news);
        D2();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.e((short) 5000, this.T0);
        }
        Y2();
        if (r0 != null && (newsMessage = this.J0) != null) {
            R2(r0.newsBodyGetText(newsMessage.a));
            return;
        }
        Bundle L = L();
        if (L != null) {
            W2(L.getInt("NewsPosition"));
        } else {
            this.S0.d(R.id.content, R.id.nav_quotes, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 != null) {
            r0.f((short) 5000, this.T0);
            r0.newsSave();
        }
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.Q0 = new fu1(R1(), new HashSet());
        WebView webView = (WebView) view.findViewById(R.id.news_view);
        this.M0 = webView;
        webView.setWebChromeClient(new WebChromeClient());
        this.M0.setWebViewClient(new b());
        this.M0.getSettings().setJavaScriptEnabled(true);
    }

    @Override // defpackage.oc
    public void x2(Menu menu, MenuInflater menuInflater) {
        u20 u20Var = new u20(R1());
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        MenuItem add = menu.add(0, R.id.menu_news_favorites, 0, R.string.add_to_favorites);
        if (this.R0) {
            add.setTitle(R.string.remove_from_favorites);
        } else {
            add.setTitle(R.string.add_to_favorites);
        }
        add.setIcon(this.R0 ? u20Var.c(R.drawable.ic_favorite, R.color.favorite) : u20Var.d(R.drawable.ic_favorite));
        add.setShowAsAction(2);
        if (ml1.j()) {
            return;
        }
        MenuItem add2 = menu.add(0, R.id.menu_previous_news, 0, R.string.news_previous);
        add2.setIcon(u20Var.d(R.drawable.ic_news_previous));
        add2.setShowAsAction(2);
        if (r0 != null) {
            fu1 fu1Var = this.Q0;
            add2.setEnabled(fu1Var != null && (this.L0 + 1 < fu1Var.getCount() || (r0.newsNeedFavorites() && !this.R0 && this.L0 < this.Q0.getCount())));
        }
        MenuItem add3 = menu.add(0, R.id.menu_next_news, 0, R.string.news_next);
        add3.setIcon(u20Var.d(R.drawable.ic_news_next));
        add3.setShowAsAction(2);
        add3.setEnabled(this.L0 > 0);
    }
}
