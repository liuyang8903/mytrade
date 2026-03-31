package defpackage;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class uu0 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends x91 implements lv0 {
        final /* synthetic */ Fragment m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Fragment fragment) {
            super(0);
            this.m = fragment;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c invoke() {
            f0.c i = this.m.i();
            k61.d(i, "defaultViewModelProviderFactory");
            return i;
        }
    }

    public static final ra1 b(Fragment fragment, w81 w81Var, lv0 lv0Var, lv0 lv0Var2, lv0 lv0Var3) {
        k61.e(fragment, "<this>");
        k61.e(w81Var, "viewModelClass");
        k61.e(lv0Var, "storeProducer");
        k61.e(lv0Var2, "extrasProducer");
        if (lv0Var3 == null) {
            lv0Var3 = new a(fragment);
        }
        return new e0(w81Var, lv0Var, lv0Var3, lv0Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb3 c(ra1 ra1Var) {
        return (yb3) ra1Var.getValue();
    }
}
