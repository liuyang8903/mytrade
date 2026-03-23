package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import defpackage.mx2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class xp0 implements ws0 {
    private volatile Object m;
    private final Object n = new Object();
    private final Fragment o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface a {
        wp0 g();
    }

    public xp0(Fragment fragment) {
        this.o = fragment;
    }

    private Object a() {
        mw1.c(this.o.V(), "Hilt Fragments must be attached before creating the component.");
        mw1.d(this.o.V() instanceof ws0, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.o.V().getClass());
        f(this.o);
        return ((a) vi0.a(this.o.V(), a.class)).g().a(this.o).build();
    }

    public static ContextWrapper b(Context context, Fragment fragment) {
        return new mx2.a(context, fragment);
    }

    public static ContextWrapper c(LayoutInflater layoutInflater, Fragment fragment) {
        return new mx2.a(layoutInflater, fragment);
    }

    public static final Context d(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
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

    protected void f(Fragment fragment) {
    }
}
