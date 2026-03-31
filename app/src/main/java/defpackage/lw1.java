package defpackage;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.jw1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class lw1 {
    private static final Object a = new Object();
    private static final Object b = new Object();

    static Bundle a(jw1.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat d = aVar.d();
        bundle.putInt("icon", d != null ? d.e() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    private static Bundle b(vd2 vd2Var) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(vd2[] vd2VarArr) {
        if (vd2VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[vd2VarArr.length];
        for (int i = 0; i < vd2VarArr.length; i++) {
            vd2 vd2Var = vd2VarArr[i];
            bundleArr[i] = b(null);
        }
        return bundleArr;
    }
}
