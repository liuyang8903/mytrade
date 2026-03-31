package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.i;
import androidx.lifecycle.l;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class db3 implements yw0 {
    private volatile Object m;
    private final Object n = new Object();
    private final boolean o;
    private final View p;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface b {
        cb3 e();
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {
        ed3 O();
    }

    public db3(View view, boolean z) {
        this.p = view;
        this.o = z;
    }

    private Object a() {
        yw0 b2 = b(false);
        return this.o ? ((c) il0.a(b2, c.class)).O().a(this.p).build() : ((b) il0.a(b2, b.class)).e().a(this.p).build();
    }

    private yw0 b(boolean z) {
        if (this.o) {
            Context c2 = c(a.class, z);
            if (c2 instanceof a) {
                return (yw0) ((a) c2).d();
            }
            if (z) {
                return null;
            }
            z42.d(!(r7 instanceof yw0), "%s, @WithFragmentBindings Hilt view must be attached to an @AndroidEntryPoint Fragment. Was attached to context %s", this.p.getClass(), c(yw0.class, z).getClass().getName());
        } else {
            Object c3 = c(yw0.class, z);
            if (c3 instanceof yw0) {
                return (yw0) c3;
            }
            if (z) {
                return null;
            }
        }
        throw new IllegalStateException(String.format("%s, Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.", this.p.getClass()));
    }

    private Context c(Class cls, boolean z) {
        Context d = d(this.p.getContext(), cls);
        if (d != r80.a(d.getApplicationContext())) {
            return d;
        }
        z42.d(z, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", this.p.getClass());
        return null;
    }

    private static Context d(Context context, Class cls) {
        while ((context instanceof ContextWrapper) && !cls.isInstance(context)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // defpackage.yw0
    public Object e() {
        if (this.m == null) {
            synchronized (this.n) {
                try {
                    if (this.m == null) {
                        this.m = a();
                    }
                } finally {
                }
            }
        }
        return this.m;
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends ContextWrapper {
        private Fragment a;
        private LayoutInflater b;
        private LayoutInflater c;
        private final l d;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: db3$a$a, reason: collision with other inner class name */
        class C0087a implements l {
            C0087a() {
            }

            @Override // androidx.lifecycle.l
            public void b(ob1 ob1Var, i.a aVar) {
                if (aVar == i.a.ON_DESTROY) {
                    a.this.a = null;
                    a.this.b = null;
                    a.this.c = null;
                }
            }
        }

        a(Context context, Fragment fragment) {
            super((Context) z42.b(context));
            C0087a c0087a = new C0087a();
            this.d = c0087a;
            this.b = null;
            Fragment fragment2 = (Fragment) z42.b(fragment);
            this.a = fragment2;
            fragment2.G().a(c0087a);
        }

        Fragment d() {
            z42.c(this.a, "The fragment has already been destroyed.");
            return this.a;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if (!"layout_inflater".equals(str)) {
                return getBaseContext().getSystemService(str);
            }
            if (this.c == null) {
                if (this.b == null) {
                    this.b = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
                }
                this.c = this.b.cloneInContext(this);
            }
            return this.c;
        }

        a(LayoutInflater layoutInflater, Fragment fragment) {
            super((Context) z42.b(((LayoutInflater) z42.b(layoutInflater)).getContext()));
            C0087a c0087a = new C0087a();
            this.d = c0087a;
            this.b = layoutInflater;
            Fragment fragment2 = (Fragment) z42.b(fragment);
            this.a = fragment2;
            fragment2.G().a(c0087a);
        }
    }
}
