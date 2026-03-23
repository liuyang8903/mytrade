package defpackage;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class wq0 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends z41 implements jr0 {
        final /* synthetic */ Fragment n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Fragment fragment) {
            super(0);
            this.n = fragment;
        }

        @Override // defpackage.jr0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c b() {
            f0.c i = this.n.i();
            v11.d(i, "defaultViewModelProviderFactory");
            return i;
        }
    }

    public static final t51 b(Fragment fragment, c41 c41Var, jr0 jr0Var, jr0 jr0Var2, jr0 jr0Var3) {
        v11.e(fragment, "<this>");
        v11.e(c41Var, "viewModelClass");
        v11.e(jr0Var, "storeProducer");
        v11.e(jr0Var2, "extrasProducer");
        if (jr0Var3 == null) {
            jr0Var3 = new a(fragment);
        }
        return new e0(c41Var, jr0Var, jr0Var3, jr0Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gy2 c(t51 t51Var) {
        return (gy2) t51Var.getValue();
    }
}
