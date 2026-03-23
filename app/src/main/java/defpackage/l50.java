package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class l50 {
    private final hn2 a;
    private final Context b;
    private final Object c;
    private final LinkedHashSet d;
    private Object e;

    protected l50(Context context, hn2 hn2Var) {
        v11.e(context, "context");
        v11.e(hn2Var, "taskExecutor");
        this.a = hn2Var;
        Context applicationContext = context.getApplicationContext();
        v11.d(applicationContext, "context.applicationContext");
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List list, l50 l50Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((j50) it.next()).a(l50Var.e);
        }
    }

    public final void c(j50 j50Var) {
        String str;
        v11.e(j50Var, "listener");
        synchronized (this.c) {
            try {
                if (this.d.add(j50Var)) {
                    if (this.d.size() == 1) {
                        this.e = e();
                        e91 e = e91.e();
                        str = m50.a;
                        e.a(str, getClass().getSimpleName() + ": initial state = " + this.e);
                        h();
                    }
                    j50Var.a(this.e);
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final Context d() {
        return this.b;
    }

    public abstract Object e();

    public final void f(j50 j50Var) {
        v11.e(j50Var, "listener");
        synchronized (this.c) {
            try {
                if (this.d.remove(j50Var) && this.d.isEmpty()) {
                    i();
                }
                qu2 qu2Var = qu2.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !v11.a(obj2, obj)) {
                this.e = obj;
                final List o0 = j10.o0(this.d);
                this.a.b().execute(new Runnable() { // from class: k50
                    @Override // java.lang.Runnable
                    public final void run() {
                        l50.b(o0, this);
                    }
                });
                qu2 qu2Var = qu2.a;
            }
        }
    }

    public abstract void h();

    public abstract void i();
}
