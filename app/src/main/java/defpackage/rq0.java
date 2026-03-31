package defpackage;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rq0 {
    private final String a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;
    private final String f;
    private final String g;

    private rq0(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        x42.q(!uu2.a(str), "ApplicationId must be set.");
        this.b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
    }

    public static rq0 a(Context context) {
        qu2 qu2Var = new qu2(context);
        String a = qu2Var.a("google_app_id");
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return new rq0(a, qu2Var.a("google_api_key"), qu2Var.a("firebase_database_url"), qu2Var.a("ga_trackingId"), qu2Var.a("gcm_defaultSenderId"), qu2Var.a("google_storage_bucket"), qu2Var.a("project_id"));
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
        if (!(obj instanceof rq0)) {
            return false;
        }
        rq0 rq0Var = (rq0) obj;
        return rx1.a(this.b, rq0Var.b) && rx1.a(this.a, rq0Var.a) && rx1.a(this.c, rq0Var.c) && rx1.a(this.d, rq0Var.d) && rx1.a(this.e, rq0Var.e) && rx1.a(this.f, rq0Var.f) && rx1.a(this.g, rq0Var.g);
    }

    public int hashCode() {
        return rx1.b(this.b, this.a, this.c, this.d, this.e, this.f, this.g);
    }

    public String toString() {
        return rx1.c(this).a("applicationId", this.b).a("apiKey", this.a).a("databaseUrl", this.c).a("gcmSenderId", this.e).a("storageBucket", this.f).a("projectId", this.g).toString();
    }
}
