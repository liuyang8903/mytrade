package defpackage;

import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.lo1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class no1 {
    private static final Object a = new Object();
    private static final Object b = new Object();

    static Bundle a(lo1.a aVar) {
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

    private static Bundle b(c42 c42Var) {
        new Bundle();
        throw null;
    }

    private static Bundle[] c(c42[] c42VarArr) {
        if (c42VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[c42VarArr.length];
        for (int i = 0; i < c42VarArr.length; i++) {
            c42 c42Var = c42VarArr[i];
            bundleArr[i] = b(null);
        }
        return bundleArr;
    }
}
