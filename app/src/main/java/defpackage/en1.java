package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.terminal.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class en1 {
    private final String b;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private final Uri.Builder a = new Uri.Builder();
    private boolean c = true;

    private en1(String str) {
        this.b = str;
    }

    public static en1 c(String str) {
        return new en1(str);
    }

    public String a() {
        if (this.c) {
            this.a.clearQuery();
            if (!TextUtils.isEmpty(this.h)) {
                this.a.appendQueryParameter("iAuth", this.h);
            }
            if (TextUtils.isEmpty(this.d)) {
                this.a.appendQueryParameter("utm_campaign", "mt4android");
            } else {
                this.a.appendQueryParameter("utm_campaign", this.d);
            }
            this.a.appendQueryParameter("utm_medium", "app");
            if (TextUtils.isEmpty(this.g)) {
                this.a.appendQueryParameter("utm_source", "metaquotes.mt4.android");
            } else {
                this.a.appendQueryParameter("utm_source", this.g);
            }
            if (!TextUtils.isEmpty(this.e)) {
                this.a.appendQueryParameter("utm_term", this.e);
            }
            if (!TextUtils.isEmpty(this.f)) {
                this.a.appendQueryParameter("utm_content", this.f);
            }
            a r0 = a.r0();
            String networkLinkId = r0 != null ? r0.networkLinkId() : null;
            if (!TextUtils.isEmpty(networkLinkId)) {
                this.a.appendQueryParameter("utm_link", networkLinkId);
            }
            String uniq = FintezaConnect.getUniq();
            if (!TextUtils.isEmpty(uniq)) {
                this.a.appendQueryParameter("utm_uniq", uniq);
            }
            this.a.appendQueryParameter("utm_codepage", fd1.k());
        }
        return this.b + this.a;
    }

    public en1 b(String str) {
        this.d = str;
        return this;
    }

    public en1 d(String str) {
        this.g = str;
        return this;
    }
}
