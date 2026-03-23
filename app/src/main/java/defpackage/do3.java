package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class do3 extends qo3 {
    do3(go3 go3Var, String str, Boolean bool, boolean z) {
        super(go3Var, str, bool, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.qo3
    final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (bn3.c.matcher(obj).matches()) {
            return Boolean.TRUE;
        }
        if (bn3.d.matcher(obj).matches()) {
            return Boolean.FALSE;
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + super.c() + ": " + ((String) obj));
        return null;
    }
}
