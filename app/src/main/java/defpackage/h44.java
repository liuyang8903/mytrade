package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class h44 extends t44 {
    h44(j44 j44Var, String str, Double d, boolean z) {
        super(j44Var, "measurement.test.double_flag", d, true, null);
    }

    @Override // defpackage.t44
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            Log.e("PhenotypeFlag", "Invalid double value for " + super.c() + ": " + ((String) obj));
            return null;
        }
    }
}
