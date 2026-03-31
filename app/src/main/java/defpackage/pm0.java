package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class pm0 {
    public static final a c = new a(null);
    private static final Map d = new LinkedHashMap();
    private final ReentrantLock a;
    private final ap0 b;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ap0 c(String str) {
            return new ap0(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ReentrantLock d(String str) {
            ReentrantLock reentrantLock;
            synchronized (this) {
                try {
                    Map map = pm0.d;
                    Object obj = map.get(str);
                    if (obj == null) {
                        obj = new ReentrantLock();
                        map.put(str, obj);
                    }
                    reentrantLock = (ReentrantLock) obj;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return reentrantLock;
        }

        private a() {
        }
    }

    public pm0(String str, boolean z) {
        k61.e(str, "filename");
        a aVar = c;
        this.a = aVar.d(str);
        this.b = z ? aVar.c(str) : null;
    }

    public final Object b(lv0 lv0Var, nv0 nv0Var) {
        k61.e(lv0Var, "onLocked");
        k61.e(nv0Var, "onLockError");
        this.a.lock();
        boolean z = false;
        try {
            ap0 ap0Var = this.b;
            if (ap0Var != null) {
                ap0Var.a();
            }
            z = true;
            try {
                Object invoke = lv0Var.invoke();
                this.a.unlock();
                return invoke;
            } finally {
                ap0 ap0Var2 = this.b;
                if (ap0Var2 != null) {
                    ap0Var2.b();
                }
            }
        } catch (Throwable th) {
            try {
                if (z) {
                    throw th;
                }
                nv0Var.invoke(th);
                throw new r91();
            } catch (Throwable th2) {
                this.a.unlock();
                throw th2;
            }
        }
    }
}
