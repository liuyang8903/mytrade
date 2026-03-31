package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class g44 extends t44 {
    g44(j44 j44Var, String str, Boolean bool, boolean z) {
        super(j44Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t44
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (f34.c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (f34.d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
