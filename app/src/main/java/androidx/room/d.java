package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.a;
import androidx.room.b;
import androidx.room.c;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.k61;
import defpackage.l61;
import defpackage.lo1;
import defpackage.nr0;
import defpackage.nw2;
import defpackage.or0;
import defpackage.s80;
import defpackage.th;
import defpackage.u80;
import defpackage.uo2;
import defpackage.w90;
import defpackage.wp2;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class d {
    private final String a;
    private final androidx.room.c b;
    private final Context c;
    private final w90 d;
    private final AtomicBoolean e;
    private int f;
    private androidx.room.b g;
    private final lo1 h;
    private final c i;
    private final androidx.room.a j;
    private final ServiceConnection k;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a implements nr0 {
        final /* synthetic */ nr0 m;
        final /* synthetic */ String[] n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: androidx.room.d$a$a, reason: collision with other inner class name */
        public static final class C0040a implements or0 {
            final /* synthetic */ or0 m;
            final /* synthetic */ String[] n;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: androidx.room.d$a$a$a, reason: collision with other inner class name */
            public static final class C0041a extends u80 {
                /* synthetic */ Object m;
                int n;

                public C0041a(s80 s80Var) {
                    super(s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    this.m = obj;
                    this.n |= Integer.MIN_VALUE;
                    return C0040a.this.a(null, this);
                }
            }

            public C0040a(or0 or0Var, String[] strArr) {
                this.m = or0Var;
                this.n = strArr;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            @Override // defpackage.or0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object a(java.lang.Object r11, defpackage.s80 r12) {
                /*
                    r10 = this;
                    boolean r0 = r12 instanceof androidx.room.d.a.C0040a.C0041a
                    if (r0 == 0) goto L13
                    r0 = r12
                    androidx.room.d$a$a$a r0 = (androidx.room.d.a.C0040a.C0041a) r0
                    int r1 = r0.n
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.n = r1
                    goto L18
                L13:
                    androidx.room.d$a$a$a r0 = new androidx.room.d$a$a$a
                    r0.<init>(r12)
                L18:
                    java.lang.Object r12 = r0.m
                    java.lang.Object r1 = defpackage.l61.e()
                    int r2 = r0.n
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    defpackage.bf2.b(r12)
                    goto L77
                L29:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L31:
                    defpackage.bf2.b(r12)
                    or0 r12 = r10.m
                    java.util.Set r11 = (java.util.Set) r11
                    java.util.Set r2 = defpackage.uo2.b()
                    java.lang.String[] r4 = r10.n
                    int r5 = r4.length
                    r6 = 0
                L40:
                    if (r6 >= r5) goto L61
                    r7 = r4[r6]
                    java.util.Iterator r8 = r11.iterator()
                L48:
                    boolean r9 = r8.hasNext()
                    if (r9 == 0) goto L5e
                    java.lang.Object r9 = r8.next()
                    java.lang.String r9 = (java.lang.String) r9
                    boolean r9 = defpackage.vu2.x(r7, r9, r3)
                    if (r9 == 0) goto L48
                    r2.add(r7)
                    goto L48
                L5e:
                    int r6 = r6 + 1
                    goto L40
                L61:
                    java.util.Set r11 = defpackage.uo2.a(r2)
                    boolean r2 = r11.isEmpty()
                    if (r2 == 0) goto L6c
                    r11 = 0
                L6c:
                    if (r11 == 0) goto L77
                    r0.n = r3
                    java.lang.Object r11 = r12.a(r11, r0)
                    if (r11 != r1) goto L77
                    return r1
                L77:
                    b83 r11 = defpackage.b83.a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.room.d.a.C0040a.a(java.lang.Object, s80):java.lang.Object");
            }
        }

        public a(nr0 nr0Var, String[] strArr) {
            this.m = nr0Var;
            this.n = strArr;
        }

        @Override // defpackage.nr0
        public Object b(or0 or0Var, s80 s80Var) {
            Object b = this.m.b(new C0040a(or0Var, this.n), s80Var);
            return b == l61.e() ? b : b83.a;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends a.AbstractBinderC0036a {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            Object n;
            int o;
            final /* synthetic */ String[] p;
            final /* synthetic */ d q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(String[] strArr, d dVar, s80 s80Var) {
                super(2, s80Var);
                this.p = strArr;
                this.q = dVar;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                return new a(this.p, this.q, s80Var);
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                Set set;
                Object e = l61.e();
                int i = this.o;
                if (i == 0) {
                    bf2.b(obj);
                    String[] strArr = this.p;
                    Set g = uo2.g(Arrays.copyOf(strArr, strArr.length));
                    lo1 lo1Var = this.q.h;
                    this.n = g;
                    this.o = 1;
                    if (lo1Var.a(g, this) == e) {
                        return e;
                    }
                    set = g;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    set = (Set) this.n;
                    bf2.b(obj);
                }
                this.q.i().q(set);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        b() {
        }

        @Override // androidx.room.a
        public void q(String[] strArr) {
            k61.e(strArr, "tables");
            ci.b(d.this.d, null, null, new a(strArr, d.this, null), 3, null);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends c.b {
        c(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.c.b
        public boolean b() {
            return true;
        }

        @Override // androidx.room.c.b
        public void c(Set set) {
            k61.e(set, "tables");
            if (d.this.e.get()) {
                return;
            }
            try {
                androidx.room.b bVar = d.this.g;
                if (bVar != null) {
                    bVar.S(d.this.f, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot broadcast invalidation", e);
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    /* renamed from: androidx.room.d$d, reason: collision with other inner class name */
    public static final class ServiceConnectionC0042d implements ServiceConnection {
        ServiceConnectionC0042d() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            k61.e(componentName, "name");
            k61.e(iBinder, "service");
            d.this.g = b.a.e(iBinder);
            d.this.j();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            k61.e(componentName, "name");
            d.this.g = null;
        }
    }

    public d(Context context, String str, androidx.room.c cVar) {
        k61.e(context, "context");
        k61.e(str, "name");
        k61.e(cVar, "invalidationTracker");
        this.a = str;
        this.b = cVar;
        this.c = context.getApplicationContext();
        this.d = cVar.l().t();
        this.e = new AtomicBoolean(true);
        this.h = wp2.a(0, 0, th.m);
        this.i = new c(cVar.m());
        this.j = new b();
        this.k = new ServiceConnectionC0042d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        try {
            androidx.room.b bVar = this.g;
            if (bVar != null) {
                this.f = bVar.z(this.j, this.a);
            }
        } catch (RemoteException e) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
        }
    }

    public final nr0 h(String[] strArr) {
        k61.e(strArr, "resolvedTableNames");
        return new a(this.h, strArr);
    }

    public final androidx.room.c i() {
        return this.b;
    }

    public final void k(Intent intent) {
        k61.e(intent, "serviceIntent");
        if (this.e.compareAndSet(true, false)) {
            this.c.bindService(intent, this.k, 1);
            this.b.i(this.i);
        }
    }

    public final void l() {
        if (this.e.compareAndSet(false, true)) {
            this.b.w(this.i);
            try {
                androidx.room.b bVar = this.g;
                if (bVar != null) {
                    bVar.U(this.j, this.f);
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e);
            }
            this.c.unbindService(this.k);
        }
    }
}
