package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gn0 {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;

    private gn0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        kw1.q(!xi2.a(str), "ApplicationId must be set.");
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static gn0 a(Context context) {
        ti2 ti2Var = new ti2(context);
        String a = ti2Var.a("google_app_id");
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return new gn0(a, ti2Var.a("google_api_key"), ti2Var.a("firebase_database_url"), ti2Var.a("ga_trackingId"), ti2Var.a("gcm_defaultSenderId"), ti2Var.a("google_storage_bucket"), ti2Var.a("project_id"));
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.e;
    }

    public String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof gn0)) {
            return false;
        }
        gn0 gn0Var = (gn0) obj;
        return sp1.a(this.b, gn0Var.b) && sp1.a(this.a, gn0Var.a) && sp1.a(this.c, gn0Var.c) && sp1.a(this.d, gn0Var.d) && sp1.a(this.e, gn0Var.e) && sp1.a(this.f, gn0Var.f) && sp1.a(this.g, gn0Var.g);
    }

    public int hashCode() {
        return sp1.b(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
    }

    public String toString() {
        return sp1.c(this).a("applicationId", this.b).a("apiKey", this.a).a("databaseUrl", this.c).a("gcmSenderId", this.e).a("storageBucket", this.f).a("projectId", this.g).toString();
    }
}
