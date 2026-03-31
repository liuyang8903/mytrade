package defpackage;

import android.text.TextUtils;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class rd0 implements dn1 {
    private static final a a = new a(null);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    @Override // defpackage.dn1
    public void a(cn1 cn1Var) {
        k61.e(cn1Var, "builder");
        if (TextUtils.isEmpty(cn1Var.d())) {
            cn1Var.b("utm_campaign", "mt4android");
        }
        if (TextUtils.isEmpty(cn1Var.i())) {
            cn1Var.b("utm_source", "metaquotes.mt4.android");
        }
    }
}
