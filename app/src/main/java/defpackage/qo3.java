package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qo3 {
    private static volatile ho3 h;
    public static final /* synthetic */ int l = 0;
    final go3 a;
    final String b;
    private final Object c;
    private volatile int d = -1;
    private volatile Object e;
    private final boolean f;
    private static final Object g = new Object();
    private static final AtomicReference i = new AtomicReference();
    private static final to3 j = new to3(new Object() { // from class: bo3
    }, null);
    private static final AtomicInteger k = new AtomicInteger();

    /* synthetic */ qo3(go3 go3Var, String str, Object obj, boolean z, io3 io3Var) {
        if (go3Var.b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.a = go3Var;
        this.b = str;
        this.c = obj;
        this.f = true;
    }

    public static void d() {
        k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (h == null) {
            Object obj = g;
            synchronized (obj) {
                try {
                    if (h == null) {
                        synchronized (obj) {
                            ho3 ho3Var = h;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            if (ho3Var != null) {
                                if (ho3Var.a() != context) {
                                }
                            }
                            on3.e();
                            so3.c();
                            vn3.e();
                            h = new ln3(context, fp3.a(new zo3() { // from class: ao3
                                @Override // defpackage.zo3
                                public final Object a() {
                                    Context context2 = context;
                                    int i2 = qo3.l;
                                    return wn3.a(context2);
                                }
                            }));
                            k.incrementAndGet();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                } finally {
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:22:0x0069, B:24:0x0073, B:27:0x00a4, B:29:0x00b4, B:31:0x00c8, B:32:0x00cb, B:33:0x00cf, B:34:0x007c, B:36:0x0082, B:39:0x0094, B:41:0x009a, B:43:0x00a2, B:44:0x0092, B:48:0x0059, B:49:0x00d4, B:50:0x00d9, B:51:0x00da), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:22:0x0069, B:24:0x0073, B:27:0x00a4, B:29:0x00b4, B:31:0x00c8, B:32:0x00cb, B:33:0x00cf, B:34:0x007c, B:36:0x0082, B:39:0x0094, B:41:0x009a, B:43:0x00a2, B:44:0x0092, B:48:0x0059, B:49:0x00d4, B:50:0x00d9, B:51:0x00da), top: B:11:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a2 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:22:0x0069, B:24:0x0073, B:27:0x00a4, B:29:0x00b4, B:31:0x00c8, B:32:0x00cb, B:33:0x00cf, B:34:0x007c, B:36:0x0082, B:39:0x0094, B:41:0x009a, B:43:0x00a2, B:44:0x0092, B:48:0x0059, B:49:0x00d4, B:50:0x00d9, B:51:0x00da), top: B:11:0x001c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b() {
        /*
            Method dump skipped, instructions count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo3.b():java.lang.Object");
    }

    public final String c() {
        String str = this.a.d;
        return this.b;
    }
}
