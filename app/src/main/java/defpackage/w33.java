package defpackage;

import android.os.Build;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class w33 {
    public static final b d = new b(null);
    private final UUID a;
    private final a43 b;
    private final Set c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static abstract class a {
        private final Class a;
        private boolean b;
        private UUID c;
        private a43 d;
        private final Set e;

        public a(Class cls) {
            v11.e(cls, "workerClass");
            this.a = cls;
            UUID randomUUID = UUID.randomUUID();
            v11.d(randomUUID, "randomUUID()");
            this.c = randomUUID;
            String uuid = this.c.toString();
            v11.d(uuid, "id.toString()");
            String name = cls.getName();
            v11.d(name, "workerClass.name");
            this.d = new a43(uuid, name);
            String name2 = cls.getName();
            v11.d(name2, "workerClass.name");
            this.e = sd2.e(name2);
        }

        public final w33 a() {
            w33 b = b();
            q50 q50Var = this.d.j;
            int i = Build.VERSION.SDK_INT;
            boolean z = (i >= 24 && q50Var.g()) || q50Var.h() || q50Var.i() || (i >= 23 && q50Var.j());
            a43 a43Var = this.d;
            if (a43Var.q) {
                if (z) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (a43Var.g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            if (a43Var.k() == null) {
                a43 a43Var2 = this.d;
                a43Var2.p(w33.d.b(a43Var2.c));
            }
            UUID randomUUID = UUID.randomUUID();
            v11.d(randomUUID, "randomUUID()");
            j(randomUUID);
            return b;
        }

        public abstract w33 b();

        public final boolean c() {
            return this.b;
        }

        public final UUID d() {
            return this.c;
        }

        public final Set e() {
            return this.e;
        }

        public abstract a f();

        public final a43 g() {
            return this.d;
        }

        public final a h(ob obVar, long j, TimeUnit timeUnit) {
            v11.e(obVar, "backoffPolicy");
            v11.e(timeUnit, "timeUnit");
            this.b = true;
            a43 a43Var = this.d;
            a43Var.l = obVar;
            a43Var.o(timeUnit.toMillis(j));
            return f();
        }

        public final a i(q50 q50Var) {
            v11.e(q50Var, "constraints");
            this.d.j = q50Var;
            return f();
        }

        public final a j(UUID uuid) {
            v11.e(uuid, "id");
            this.c = uuid;
            String uuid2 = uuid.toString();
            v11.d(uuid2, "id.toString()");
            this.d = new a43(uuid2, this.d);
            return f();
        }

        public a k(long j, TimeUnit timeUnit) {
            v11.e(timeUnit, "timeUnit");
            this.d.g = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.d.g) {
                return f();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final a l(androidx.work.b bVar) {
            v11.e(bVar, "inputData");
            this.d.e = bVar;
            return f();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            List a0 = yi2.a0(str, new String[]{"."}, false, 0, 6, null);
            String str2 = a0.size() == 1 ? (String) a0.get(0) : (String) j10.Y(a0);
            return str2.length() <= 127 ? str2 : yi2.j0(str2, 127);
        }

        private b() {
        }
    }

    public w33(UUID uuid, a43 a43Var, Set set) {
        v11.e(uuid, "id");
        v11.e(a43Var, "workSpec");
        v11.e(set, "tags");
        this.a = uuid;
        this.b = a43Var;
        this.c = set;
    }

    public UUID a() {
        return this.a;
    }

    public final String b() {
        String uuid = a().toString();
        v11.d(uuid, "id.toString()");
        return uuid;
    }

    public final Set c() {
        return this.c;
    }

    public final a43 d() {
        return this.b;
    }
}
