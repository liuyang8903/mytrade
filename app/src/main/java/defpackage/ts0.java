package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import defpackage.ys0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
abstract class ts0 {
    static final bf1 a = new bf1(16);
    private static final ExecutorService b = ce2.a("fonts-androidx", 10, 10000);
    static final Object c = new Object();
    static final br2 d = new br2();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements Callable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ qs0 c;
        final /* synthetic */ int d;

        a(String str, Context context, qs0 qs0Var, int i) {
            this.a = str;
            this.b = context;
            this.c = qs0Var;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            List a;
            String str = this.a;
            Context context = this.b;
            a = ss0.a(new Object[]{this.c});
            return ts0.c(str, context, a, this.d);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements a70 {
        final /* synthetic */ yi a;

        b(yi yiVar) {
            this.a = yiVar;
        }

        @Override // defpackage.a70
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.a.b(eVar);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements Callable {
        final /* synthetic */ String a;
        final /* synthetic */ Context b;
        final /* synthetic */ List c;
        final /* synthetic */ int d;

        c(String str, Context context, List list, int i) {
            this.a = str;
            this.b = context;
            this.c = list;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return ts0.c(this.a, this.b, this.c, this.d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements a70 {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // defpackage.a70
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (ts0.c) {
                try {
                    br2 br2Var = ts0.d;
                    ArrayList arrayList = (ArrayList) br2Var.get(this.a);
                    if (arrayList == null) {
                        return;
                    }
                    br2Var.remove(this.a);
                    for (int i = 0; i < arrayList.size(); i++) {
                        ((a70) arrayList.get(i)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((qs0) list.get(i2)).d());
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    private static int b(ys0.a aVar) {
        int i = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        ys0.b[] c2 = aVar.c();
        if (c2 != null && c2.length != 0) {
            i = 0;
            for (ys0.b bVar : c2) {
                int b2 = bVar.b();
                if (b2 != 0) {
                    if (b2 < 0) {
                        return -3;
                    }
                    return b2;
                }
            }
        }
        return i;
    }

    static e c(String str, Context context, List list, int i) {
        g33.c("getFontSync");
        try {
            bf1 bf1Var = a;
            Typeface typeface = (Typeface) bf1Var.c(str);
            if (typeface != null) {
                return new e(typeface);
            }
            ys0.a e2 = ps0.e(context, list, null);
            int b2 = b(e2);
            if (b2 != 0) {
                return new e(b2);
            }
            Typeface b3 = (!e2.f() || Build.VERSION.SDK_INT < 29) ? a63.b(context, null, e2.c(), i) : a63.c(context, null, e2.d(), i);
            if (b3 == null) {
                return new e(-3);
            }
            bf1Var.d(str, b3);
            return new e(b3);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } finally {
            g33.f();
        }
    }

    static Typeface d(Context context, List list, int i, Executor executor, yi yiVar) {
        String a2 = a(list, i);
        Typeface typeface = (Typeface) a.c(a2);
        if (typeface != null) {
            yiVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(yiVar);
        synchronized (c) {
            try {
                br2 br2Var = d;
                ArrayList arrayList = (ArrayList) br2Var.get(a2);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                br2Var.put(a2, arrayList2);
                c cVar = new c(a2, context, list, i);
                if (executor == null) {
                    executor = b;
                }
                ce2.c(executor, cVar, new d(a2));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, qs0 qs0Var, yi yiVar, int i, int i2) {
        List a2;
        List a3;
        a2 = ss0.a(new Object[]{qs0Var});
        String a4 = a(a2, i);
        Typeface typeface = (Typeface) a.c(a4);
        if (typeface != null) {
            yiVar.b(new e(typeface));
            return typeface;
        }
        if (i2 == -1) {
            a3 = ss0.a(new Object[]{qs0Var});
            e c2 = c(a4, context, a3, i);
            yiVar.b(c2);
            return c2.a;
        }
        try {
            e eVar = (e) ce2.d(b, new a(a4, context, qs0Var, i), i2);
            yiVar.b(eVar);
            return eVar.a;
        } catch (InterruptedException unused) {
            yiVar.b(new e(-3));
            return null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
