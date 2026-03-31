package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.f0;
import defpackage.fj2;
import defpackage.k61;
import defpackage.kj2;
import defpackage.la0;
import defpackage.lb3;
import defpackage.lj2;
import defpackage.t81;
import defpackage.w81;
import defpackage.y4;
import java.lang.reflect.Constructor;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class b0 extends f0.e implements f0.c {
    private Application a;
    private final f0.c b;
    private Bundle c;
    private i d;
    private fj2 e;

    public b0() {
        this.b = new f0.a();
    }

    @Override // androidx.lifecycle.f0.c
    public lb3 a(Class cls) {
        k61.e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.f0.c
    public lb3 b(Class cls, la0 la0Var) {
        List list;
        Constructor c;
        List list2;
        k61.e(cls, "modelClass");
        k61.e(la0Var, "extras");
        String str = (String) la0Var.a(f0.c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (la0Var.a(a0.a) == null || la0Var.a(a0.b) == null) {
            if (this.d != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) la0Var.a(f0.a.g);
        boolean isAssignableFrom = y4.class.isAssignableFrom(cls);
        if (!isAssignableFrom || application == null) {
            list = lj2.b;
            c = lj2.c(cls, list);
        } else {
            list2 = lj2.a;
            c = lj2.c(cls, list2);
        }
        return c == null ? this.b.b(cls, la0Var) : (!isAssignableFrom || application == null) ? lj2.d(cls, c, a0.a(la0Var)) : lj2.d(cls, c, application, a0.a(la0Var));
    }

    @Override // androidx.lifecycle.f0.c
    public lb3 c(w81 w81Var, la0 la0Var) {
        k61.e(w81Var, "modelClass");
        k61.e(la0Var, "extras");
        return b(t81.a(w81Var), la0Var);
    }

    @Override // androidx.lifecycle.f0.e
    public void d(lb3 lb3Var) {
        k61.e(lb3Var, "viewModel");
        if (this.d != null) {
            fj2 fj2Var = this.e;
            k61.b(fj2Var);
            i iVar = this.d;
            k61.b(iVar);
            h.a(lb3Var, fj2Var, iVar);
        }
    }

    public final lb3 e(String str, Class cls) {
        List list;
        Constructor c;
        lb3 d;
        Application application;
        List list2;
        k61.e(str, "key");
        k61.e(cls, "modelClass");
        i iVar = this.d;
        if (iVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = y4.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.a == null) {
            list = lj2.b;
            c = lj2.c(cls, list);
        } else {
            list2 = lj2.a;
            c = lj2.c(cls, list2);
        }
        if (c == null) {
            return this.a != null ? this.b.a(cls) : f0.d.a.a().a(cls);
        }
        fj2 fj2Var = this.e;
        k61.b(fj2Var);
        z b = h.b(fj2Var, iVar, str, this.c);
        if (!isAssignableFrom || (application = this.a) == null) {
            d = lj2.d(cls, c, b.u());
        } else {
            k61.b(application);
            d = lj2.d(cls, c, application, b.u());
        }
        d.c("androidx.lifecycle.savedstate.vm.tag", b);
        return d;
    }

    public b0(Application application, kj2 kj2Var, Bundle bundle) {
        f0.a aVar;
        k61.e(kj2Var, "owner");
        this.e = kj2Var.u();
        this.d = kj2Var.G();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            aVar = f0.a.e.a(application);
        } else {
            aVar = new f0.a();
        }
        this.b = aVar;
    }
}
