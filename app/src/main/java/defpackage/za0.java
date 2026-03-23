package defpackage;

import android.content.Context;
import android.util.Base64OutputStream;
import defpackage.av0;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class za0 implements zu0, av0 {
    private final oy1 a;
    private final Context b;
    private final oy1 c;
    private final Set d;
    private final Executor e;

    private za0(final Context context, final String str, Set set, oy1 oy1Var, Executor executor) {
        this(new oy1() { // from class: wa0
            @Override // defpackage.oy1
            public final Object get() {
                return za0.d(context, str);
            }
        }, set, executor, oy1Var, context);
    }

    public static /* synthetic */ String c(za0 za0Var) {
        String byteArrayOutputStream;
        synchronized (za0Var) {
            try {
                hv0 hv0Var = (hv0) za0Var.a.get();
                List c = hv0Var.c();
                hv0Var.b();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < c.size(); i++) {
                    iv0 iv0Var = (iv0) c.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", iv0Var.c());
                    jSONObject.put("dates", new JSONArray((Collection) iv0Var.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    public static /* synthetic */ hv0 d(Context context, String str) {
        return new hv0(context, str);
    }

    public static /* synthetic */ za0 e(sz1 sz1Var, t30 t30Var) {
        return new za0((Context) t30Var.a(Context.class), ((km0) t30Var.a(km0.class)).n(), t30Var.e(xu0.class), t30Var.c(wv2.class), (Executor) t30Var.g(sz1Var));
    }

    public static /* synthetic */ Void f(za0 za0Var) {
        synchronized (za0Var) {
            ((hv0) za0Var.a.get()).k(System.currentTimeMillis(), ((wv2) za0Var.c.get()).a());
        }
        return null;
    }

    public static n30 g() {
        final sz1 a = sz1.a(lb.class, Executor.class);
        return n30.f(za0.class, zu0.class, av0.class).b(mc0.k(Context.class)).b(mc0.k(km0.class)).b(mc0.m(xu0.class)).b(mc0.l(wv2.class)).b(mc0.j(a)).f(new z30() { // from class: va0
            @Override // defpackage.z30
            public final Object a(t30 t30Var) {
                return za0.e(sz1.this, t30Var);
            }
        }).d();
    }

    @Override // defpackage.zu0
    public bn2 a() {
        return !ew2.a(this.b) ? mn2.e("") : mn2.c(this.e, new Callable() { // from class: xa0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return za0.c(za0.this);
            }
        });
    }

    @Override // defpackage.av0
    public synchronized av0.a b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        hv0 hv0Var = (hv0) this.a.get();
        if (!hv0Var.i(currentTimeMillis)) {
            return av0.a.NONE;
        }
        hv0Var.g();
        return av0.a.GLOBAL;
    }

    public bn2 h() {
        return this.d.size() <= 0 ? mn2.e(null) : !ew2.a(this.b) ? mn2.e(null) : mn2.c(this.e, new Callable() { // from class: ya0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return za0.f(za0.this);
            }
        });
    }

    za0(oy1 oy1Var, Set set, Executor executor, oy1 oy1Var2, Context context) {
        this.a = oy1Var;
        this.d = set;
        this.e = executor;
        this.c = oy1Var2;
        this.b = context;
    }
}
