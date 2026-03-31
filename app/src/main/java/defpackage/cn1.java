package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class cn1 {
    private String b;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private final Set j;
    private final y73 k;
    private final s63 l;
    private final Uri.Builder a = new Uri.Builder();
    private boolean c = true;

    public cn1(Set set, y73 y73Var, s63 s63Var) {
        this.j = set;
        this.k = y73Var;
        this.l = s63Var;
    }

    public cn1 a(boolean z) {
        this.c = z;
        return this;
    }

    public void b(String str, String str2) {
        this.a.appendQueryParameter(str, str2);
    }

    public String c() {
        if (this.c) {
            this.a.clearQuery();
            if (!TextUtils.isEmpty(this.i)) {
                this.a.appendQueryParameter("iAuth", this.i);
            }
            if (!TextUtils.isEmpty(this.d)) {
                this.a.appendQueryParameter("utm_campaign", this.d);
            }
            this.a.appendQueryParameter("utm_medium", "app");
            if (!TextUtils.isEmpty(this.h)) {
                this.a.appendQueryParameter("utm_source", this.h);
            }
            if (!TextUtils.isEmpty(this.e)) {
                this.a.appendQueryParameter("utm_term", this.e);
            }
            if (!TextUtils.isEmpty(this.f)) {
                this.a.appendQueryParameter("utm_content", this.f);
            }
            String a = this.k.a();
            if (!TextUtils.isEmpty(a)) {
                this.a.appendQueryParameter("utm_uniq", a);
            }
            this.a.appendQueryParameter("utm_codepage", this.l.a());
            Iterator it = this.j.iterator();
            while (it.hasNext()) {
                ((dn1) it.next()).a(this);
            }
        }
        String str = this.b + this.a.toString();
        if (TextUtils.isEmpty(this.g)) {
            return str;
        }
        return str + "&source=" + this.g;
    }

    public String d() {
        return this.d;
    }

    public cn1 e(String str) {
        this.f = str;
        return this;
    }

    public void f(Context context) {
        sc3.f(context, c());
    }

    public cn1 g(String str) {
        this.e = str;
        return this;
    }

    public cn1 h(String str) {
        this.b = str;
        return this;
    }

    public String i() {
        return this.h;
    }
}
