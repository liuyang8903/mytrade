package defpackage;

import android.os.Build;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class wi3 {
    public static final b d = new b(null);
    private final UUID a;
    private final aj3 b;
    private final Set c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class a {
        private final Class a;
        private boolean b;
        private UUID c;
        private aj3 d;
        private final Set e;

        public a(Class cls) {
            k61.e(cls, "workerClass");
            this.a = cls;
            UUID randomUUID = UUID.randomUUID();
            k61.d(randomUUID, "randomUUID(...)");
            this.c = randomUUID;
            String uuid = this.c.toString();
            k61.d(uuid, "toString(...)");
            String name = cls.getName();
            k61.d(name, "getName(...)");
            this.d = new aj3(uuid, name);
            String name2 = cls.getName();
            k61.d(name2, "getName(...)");
            this.e = uo2.e(name2);
        }

        public final wi3 a() {
            wi3 b = b();
            x60 x60Var = this.d.j;
            boolean z = (Build.VERSION.SDK_INT >= 24 && x60Var.g()) || x60Var.h() || x60Var.i() || x60Var.j();
            aj3 aj3Var = this.d;
            if (aj3Var.q) {
                if (z) {
                    throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
                }
                if (aj3Var.g > 0) {
                    throw new IllegalArgumentException("Expedited jobs cannot be delayed");
                }
            }
            String l = aj3Var.l();
            if (l == null) {
                aj3 aj3Var2 = this.d;
                aj3Var2.q(wi3.d.b(aj3Var2.c));
            } else if (l.length() > 127) {
                this.d.q(vu2.y0(l, 127));
            }
            UUID randomUUID = UUID.randomUUID();
            k61.d(randomUUID, "randomUUID(...)");
            j(randomUUID);
            return b;
        }

        public abstract wi3 b();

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

        public final aj3 g() {
            return this.d;
        }

        public final a h(sb sbVar, long j, TimeUnit timeUnit) {
            k61.e(sbVar, "backoffPolicy");
            k61.e(timeUnit, "timeUnit");
            this.b = true;
            aj3 aj3Var = this.d;
            aj3Var.l = sbVar;
            aj3Var.p(timeUnit.toMillis(j));
            return f();
        }

        public final a i(x60 x60Var) {
            k61.e(x60Var, "constraints");
            this.d.j = x60Var;
            return f();
        }

        public final a j(UUID uuid) {
            k61.e(uuid, "id");
            this.c = uuid;
            String uuid2 = uuid.toString();
            k61.d(uuid2, "toString(...)");
            this.d = new aj3(uuid2, this.d);
            return f();
        }

        public a k(long j, TimeUnit timeUnit) {
            k61.e(timeUnit, "timeUnit");
            this.d.g = timeUnit.toMillis(j);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.d.g) {
                return f();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        public final a l(androidx.work.b bVar) {
            k61.e(bVar, "inputData");
            this.d.e = bVar;
            return f();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b {
        public /* synthetic */ b(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(String str) {
            List m0 = vu2.m0(str, new String[]{"."}, false, 0, 6, null);
            String str2 = m0.size() == 1 ? (String) m0.get(0) : (String) j20.e0(m0);
            return str2.length() <= 127 ? str2 : vu2.y0(str2, 127);
        }

        private b() {
        }
    }

    public wi3(UUID uuid, aj3 aj3Var, Set set) {
        k61.e(uuid, "id");
        k61.e(aj3Var, "workSpec");
        k61.e(set, "tags");
        this.a = uuid;
        this.b = aj3Var;
        this.c = set;
    }

    public UUID a() {
        return this.a;
    }

    public final String b() {
        String uuid = a().toString();
        k61.d(uuid, "toString(...)");
        return uuid;
    }

    public final Set c() {
        return this.c;
    }

    public final aj3 d() {
        return this.b;
    }
}
