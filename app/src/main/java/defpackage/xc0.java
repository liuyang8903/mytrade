package defpackage;

import android.content.Context;
import android.util.Base64OutputStream;
import defpackage.hz0;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class xc0 implements gz0, hz0 {
    private final z72 a;
    private final Context b;
    private final z72 c;
    private final Set d;
    private final Executor e;

    private xc0(final Context context, final String str, Set set, z72 z72Var, Executor executor) {
        this(new sa1(new z72() { // from class: uc0
            @Override // defpackage.z72
            public final Object get() {
                return xc0.d(context, str);
            }
        }), set, executor, z72Var, context);
    }

    public static /* synthetic */ String c(xc0 xc0Var) {
        String byteArrayOutputStream;
        synchronized (xc0Var) {
            try {
                uz0 uz0Var = (uz0) xc0Var.a.get();
                List g = uz0Var.g();
                uz0Var.f();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < g.size(); i++) {
                    vz0 vz0Var = (vz0) g.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", vz0Var.c());
                    jSONObject.put("dates", new JSONArray((Collection) vz0Var.b()));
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

    public static /* synthetic */ uz0 d(Context context, String str) {
        return new uz0(context, str);
    }

    public static /* synthetic */ xc0 e(c92 c92Var, r40 r40Var) {
        return new xc0((Context) r40Var.a(Context.class), ((vp0) r40Var.a(vp0.class)).n(), r40Var.e(ez0.class), r40Var.c(m93.class), (Executor) r40Var.g(c92Var));
    }

    public static /* synthetic */ Void f(xc0 xc0Var) {
        synchronized (xc0Var) {
            ((uz0) xc0Var.a.get()).o(System.currentTimeMillis(), ((m93) xc0Var.c.get()).a());
        }
        return null;
    }

    public static l40 g() {
        final c92 a = c92.a(pb.class, Executor.class);
        return l40.f(xc0.class, gz0.class, hz0.class).b(ie0.k(Context.class)).b(ie0.k(vp0.class)).b(ie0.m(ez0.class)).b(ie0.l(m93.class)).b(ie0.j(a)).f(new x40() { // from class: tc0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return xc0.e(c92.this, r40Var);
            }
        }).d();
    }

    @Override // defpackage.gz0
    public gz2 a() {
        return !u93.a(this.b) ? pz2.e("") : pz2.c(this.e, new Callable() { // from class: vc0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return xc0.c(xc0.this);
            }
        });
    }

    @Override // defpackage.hz0
    public synchronized hz0.a b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        uz0 uz0Var = (uz0) this.a.get();
        if (!uz0Var.m(currentTimeMillis)) {
            return hz0.a.NONE;
        }
        uz0Var.k();
        return hz0.a.GLOBAL;
    }

    public gz2 h() {
        return this.d.size() <= 0 ? pz2.e(null) : !u93.a(this.b) ? pz2.e(null) : pz2.c(this.e, new Callable() { // from class: wc0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return xc0.f(xc0.this);
            }
        });
    }

    xc0(z72 z72Var, Set set, Executor executor, z72 z72Var2, Context context) {
        this.a = z72Var;
        this.d = set;
        this.e = executor;
        this.c = z72Var2;
        this.b = context;
    }
}
