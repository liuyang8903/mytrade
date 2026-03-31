package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class s60 {
    private final kz2 a;
    private final Context b;
    private final Object c;
    private final LinkedHashSet d;
    private Object e;

    protected s60(Context context, kz2 kz2Var) {
        k61.e(context, "context");
        k61.e(kz2Var, "taskExecutor");
        this.a = kz2Var;
        Context applicationContext = context.getApplicationContext();
        k61.d(applicationContext, "getApplicationContext(...)");
        this.b = applicationContext;
        this.c = new Object();
        this.d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List list, s60 s60Var) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((q60) it.next()).a(s60Var.e);
        }
    }

    public final void c(q60 q60Var) {
        String str;
        k61.e(q60Var, "listener");
        synchronized (this.c) {
            try {
                if (this.d.add(q60Var)) {
                    if (this.d.size() == 1) {
                        this.e = e();
                        ge1 e = ge1.e();
                        str = t60.a;
                        e.a(str, getClass().getSimpleName() + ": initial state = " + this.e);
                        h();
                    }
                    q60Var.a(this.e);
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final Context d() {
        return this.b;
    }

    public abstract Object e();

    public final void f(q60 q60Var) {
        k61.e(q60Var, "listener");
        synchronized (this.c) {
            try {
                if (this.d.remove(q60Var) && this.d.isEmpty()) {
                    i();
                }
                b83 b83Var = b83.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.e;
            if (obj2 == null || !k61.a(obj2, obj)) {
                this.e = obj;
                final List v0 = j20.v0(this.d);
                this.a.b().execute(new Runnable() { // from class: r60
                    @Override // java.lang.Runnable
                    public final void run() {
                        s60.b(v0, this);
                    }
                });
                b83 b83Var = b83.a;
            }
        }
    }

    public abstract void h();

    public abstract void i();
}
