package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.i;
import androidx.lifecycle.l;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class mx2 implements ws0 {
    private volatile Object m;
    private final Object n = new Object();
    private final boolean o;
    private final View p;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        lx2 e();
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {
        jz2 O();
    }

    public mx2(View view, boolean z) {
        this.p = view;
        this.o = z;
    }

    private Object a() {
        ws0 b2 = b(false);
        return this.o ? ((c) vi0.a(b2, c.class)).O().a(this.p).build() : ((b) vi0.a(b2, b.class)).e().a(this.p).build();
    }

    private ws0 b(boolean z) {
        if (this.o) {
            Context c2 = c(a.class, z);
            if (c2 instanceof a) {
                return (ws0) ((a) c2).d();
            }
            if (z) {
                return null;
            }
            mw1.d(!(r7 instanceof ws0), "%s, @WithFragmentBindings Hilt view must be attached to an @AndroidEntryPoint Fragment. Was attached to context %s", this.p.getClass(), c(ws0.class, z).getClass().getName());
        } else {
            Object c3 = c(ws0.class, z);
            if (c3 instanceof ws0) {
                return (ws0) c3;
            }
            if (z) {
                return null;
            }
        }
        throw new IllegalStateException(String.format("%s, Hilt view must be attached to an @AndroidEntryPoint Fragment or Activity.", this.p.getClass()));
    }

    private Context c(Class cls, boolean z) {
        Context d = d(this.p.getContext(), cls);
        if (d != m70.a(d.getApplicationContext())) {
            return d;
        }
        mw1.d(z, "%s, Hilt view cannot be created using the application context. Use a Hilt Fragment or Activity context.", this.p.getClass());
        return null;
    }

    private static Context d(Context context, Class cls) {
        while ((context instanceof ContextWrapper) && !cls.isInstance(context)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    @Override // defpackage.ws0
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends ContextWrapper {
        private Fragment a;
        private LayoutInflater b;
        private LayoutInflater c;
        private final l d;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: mx2$a$a, reason: collision with other inner class name */
        class C0120a implements l {
            C0120a() {
            }

            @Override // androidx.lifecycle.l
            public void b(p61 p61Var, i.a aVar) {
                if (aVar == i.a.ON_DESTROY) {
                    a.this.a = null;
                    a.this.b = null;
                    a.this.c = null;
                }
            }
        }

        a(Context context, Fragment fragment) {
            super((Context) mw1.b(context));
            C0120a c0120a = new C0120a();
            this.d = c0120a;
            this.b = null;
            Fragment fragment2 = (Fragment) mw1.b(fragment);
            this.a = fragment2;
            fragment2.E().a(c0120a);
        }

        Fragment d() {
            mw1.c(this.a, "The fragment has already been destroyed.");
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
            super((Context) mw1.b(((LayoutInflater) mw1.b(layoutInflater)).getContext()));
            C0120a c0120a = new C0120a();
            this.d = c0120a;
            this.b = layoutInflater;
            Fragment fragment2 = (Fragment) mw1.b(fragment);
            this.a = fragment2;
            fragment2.E().a(c0120a);
        }
    }
}
