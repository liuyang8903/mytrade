package defpackage;

import android.content.Context;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class i52 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements nv0 {
        public static final a m = new a();

        a() {
            super(1);
        }

        @Override // defpackage.nv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke(Context context) {
            k61.e(context, "it");
            return j20.j();
        }
    }

    public static final uc2 a(String str, ae2 ae2Var, nv0 nv0Var, w90 w90Var) {
        k61.e(str, "name");
        k61.e(nv0Var, "produceMigrations");
        k61.e(w90Var, "scope");
        return new l52(str, ae2Var, nv0Var, w90Var);
    }

    public static /* synthetic */ uc2 b(String str, ae2 ae2Var, nv0 nv0Var, w90 w90Var, int i, Object obj) {
        if ((i & 2) != 0) {
            ae2Var = null;
        }
        if ((i & 4) != 0) {
            nv0Var = a.m;
        }
        if ((i & 8) != 0) {
            w90Var = x90.a(dg0.b().U(uv2.b(null, 1, null)));
        }
        return a(str, ae2Var, nv0Var, w90Var);
    }
}
