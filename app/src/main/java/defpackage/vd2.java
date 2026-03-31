package defpackage;

import android.app.RemoteInput;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class vd2 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a {
        public static RemoteInput a(vd2 vd2Var) {
            throw null;
        }
    }

    static RemoteInput a(vd2 vd2Var) {
        return a.a(vd2Var);
    }

    static RemoteInput[] b(vd2[] vd2VarArr) {
        if (vd2VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[vd2VarArr.length];
        for (int i = 0; i < vd2VarArr.length; i++) {
            vd2 vd2Var = vd2VarArr[i];
            remoteInputArr[i] = a(null);
        }
        return remoteInputArr;
    }
}
