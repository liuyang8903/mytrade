package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.f0;
import defpackage.c41;
import defpackage.d5;
import defpackage.p82;
import defpackage.tx2;
import defpackage.u82;
import defpackage.v11;
import defpackage.v82;
import defpackage.z31;
import defpackage.z80;
import java.lang.reflect.Constructor;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class b0 extends f0.e implements f0.c {
    private Application a;
    private final f0.c b;
    private Bundle c;
    private i d;
    private p82 e;

    public b0() {
        this.b = new f0.a();
    }

    @Override // androidx.lifecycle.f0.c
    public tx2 a(Class cls) {
        v11.e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return e(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.f0.c
    public tx2 b(Class cls, z80 z80Var) {
        List list;
        Constructor c;
        List list2;
        v11.e(cls, "modelClass");
        v11.e(z80Var, "extras");
        String str = (String) z80Var.a(f0.c);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (z80Var.a(a0.a) == null || z80Var.a(a0.b) == null) {
            if (this.d != null) {
                return e(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) z80Var.a(f0.a.g);
        boolean isAssignableFrom = d5.class.isAssignableFrom(cls);
        if (!isAssignableFrom || application == null) {
            list = v82.b;
            c = v82.c(cls, list);
        } else {
            list2 = v82.a;
            c = v82.c(cls, list2);
        }
        return c == null ? this.b.b(cls, z80Var) : (!isAssignableFrom || application == null) ? v82.d(cls, c, a0.a(z80Var)) : v82.d(cls, c, application, a0.a(z80Var));
    }

    @Override // androidx.lifecycle.f0.c
    public tx2 c(c41 c41Var, z80 z80Var) {
        v11.e(c41Var, "modelClass");
        v11.e(z80Var, "extras");
        return b(z31.a(c41Var), z80Var);
    }

    @Override // androidx.lifecycle.f0.e
    public void d(tx2 tx2Var) {
        v11.e(tx2Var, "viewModel");
        if (this.d != null) {
            p82 p82Var = this.e;
            v11.b(p82Var);
            i iVar = this.d;
            v11.b(iVar);
            h.a(tx2Var, p82Var, iVar);
        }
    }

    public final tx2 e(String str, Class cls) {
        List list;
        Constructor c;
        tx2 d;
        Application application;
        List list2;
        v11.e(str, "key");
        v11.e(cls, "modelClass");
        i iVar = this.d;
        if (iVar == null) {
            throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        boolean isAssignableFrom = d5.class.isAssignableFrom(cls);
        if (!isAssignableFrom || this.a == null) {
            list = v82.b;
            c = v82.c(cls, list);
        } else {
            list2 = v82.a;
            c = v82.c(cls, list2);
        }
        if (c == null) {
            return this.a != null ? this.b.a(cls) : f0.d.a.a().a(cls);
        }
        p82 p82Var = this.e;
        v11.b(p82Var);
        z b = h.b(p82Var, iVar, str, this.c);
        if (!isAssignableFrom || (application = this.a) == null) {
            d = v82.d(cls, c, b.q());
        } else {
            v11.b(application);
            d = v82.d(cls, c, application, b.q());
        }
        d.h("androidx.lifecycle.savedstate.vm.tag", b);
        return d;
    }

    public b0(Application application, u82 u82Var, Bundle bundle) {
        f0.a aVar;
        v11.e(u82Var, "owner");
        this.e = u82Var.u();
        this.d = u82Var.E();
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
