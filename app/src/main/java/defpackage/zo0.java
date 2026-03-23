package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import defpackage.bp0;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class zo0 {
    static final z91 a = new z91(16);
    private static final ExecutorService b = i42.a("fonts-androidx", 10, 10000);
    static final Object c = new Object();
    static final uf2 d = new uf2();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements Callable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ yo0 c;
        final /* synthetic */ int d;

        a(String str, Context context, yo0 yo0Var, int i) {
            this.a = str;
            this.b = context;
            this.c = yo0Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            return zo0.c(this.a, this.b, this.c, this.d);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements t50 {
        final /* synthetic */ ii a;

        b(ii iiVar) {
            this.a = iiVar;
        }

        @Override // defpackage.t50
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.b(eVar);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements Callable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ yo0 c;
        final /* synthetic */ int d;

        c(String str, Context context, yo0 yo0Var, int i) {
            this.a = str;
            this.b = context;
            this.c = yo0Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return zo0.c(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements t50 {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // defpackage.t50
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (zo0.c) {
                try {
                    uf2 uf2Var = zo0.d;
                    ArrayList arrayList = (ArrayList) uf2Var.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    uf2Var.remove(this.a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((t50) arrayList.get(i)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(yo0 yo0Var, int i) {
        return yo0Var.d() + "-" + i;
    }

    private static int b(bp0.a aVar) {
        int i = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        bp0.b[] b2 = aVar.b();
        if (b2 != null && b2.length != 0) {
            i = 0;
            for (bp0.b bVar : b2) {
                int b3 = bVar.b();
                if (b3 != 0) {
                    if (b3 < 0) {
                        return -3;
                    }
                    return b3;
                }
            }
        }
        return i;
    }

    static e c(String str, Context context, yo0 yo0Var, int i) {
        z91 z91Var = a;
        Typeface typeface = (Typeface) z91Var.c(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            bp0.a e2 = uo0.e(context, yo0Var, null);
            int b2 = b(e2);
            if (b2 != 0) {
                return new e(b2);
            }
            Typeface b3 = ts2.b(context, null, e2.b(), i);
            if (b3 == null) {
                return new e(-3);
            }
            z91Var.d(str, b3);
            return new e(b3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }

    static Typeface d(Context context, yo0 yo0Var, int i, Executor executor, ii iiVar) {
        String a2 = a(yo0Var, i);
        Typeface typeface = (Typeface) a.c(a2);
        if (typeface != null) {
            iiVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(iiVar);
        synchronized (c) {
            try {
                uf2 uf2Var = d;
                ArrayList arrayList = (ArrayList) uf2Var.get(a2);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                uf2Var.put(a2, arrayList2);
                c cVar = new c(a2, context, yo0Var, i);
                if (executor == null) {
                    executor = b;
                }
                i42.b(executor, cVar, new d(a2));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, yo0 yo0Var, ii iiVar, int i, int i2) {
        String a2 = a(yo0Var, i);
        Typeface typeface = (Typeface) a.c(a2);
        if (typeface != null) {
            iiVar.b(new e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            e c2 = c(a2, context, yo0Var, i);
            iiVar.b(c2);
            return c2.a;
        }
        try {
            e eVar = (e) i42.c(b, new a(a2, context, yo0Var, i), i2);
            iiVar.b(eVar);
            return eVar.a;
        } catch (InterruptedException unused) {
            iiVar.b(new e(-3));
            return null;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class e {
        final Typeface a;
        final int b;

        e(int i) {
            this.a = null;
            this.b = i;
        }

        boolean a() {
            return this.b == 0;
        }

        e(Typeface typeface) {
            this.a = typeface;
            this.b = 0;
        }
    }
}
