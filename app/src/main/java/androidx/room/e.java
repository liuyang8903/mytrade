package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.b;
import androidx.room.c;
import androidx.room.d;
import androidx.room.e;
import defpackage.v11;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class e {
    private final String a;
    private final d b;
    private final Executor c;
    private final Context d;
    private int e;
    public d.c f;
    private androidx.room.c g;
    private final androidx.room.b h;
    private final AtomicBoolean i;
    private final ServiceConnection j;
    private final Runnable k;
    private final Runnable l;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a extends d.c {
        a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.d.c
        public boolean b() {
            return true;
        }

        @Override // androidx.room.d.c
        public void c(Set set) {
            v11.e(set, "tables");
            if (e.this.j().get()) {
                return;
            }
            try {
                androidx.room.c h = e.this.h();
                if (h != null) {
                    h.S(e.this.c(), (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e) {
                Log.w("ROOM", "Cannot broadcast invalidation", e);
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b extends b.a {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(e eVar, String[] strArr) {
            v11.e(eVar, "this$0");
            v11.e(strArr, "$tables");
            eVar.e().k((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @Override // androidx.room.b
        public void q(final String[] strArr) {
            v11.e(strArr, "tables");
            Executor d = e.this.d();
            final e eVar = e.this;
            d.execute(new Runnable() { // from class: wh1
                @Override // java.lang.Runnable
                public final void run() {
                    e.b.h(e.this, strArr);
                }
            });
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class c implements ServiceConnection {
        c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            v11.e(componentName, "name");
            v11.e(iBinder, "service");
            e.this.m(c.a.e(iBinder));
            e.this.d().execute(e.this.i());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            v11.e(componentName, "name");
            e.this.d().execute(e.this.g());
            e.this.m(null);
        }
    }

    public e(Context context, String str, Intent intent, d dVar, Executor executor) {
        v11.e(context, "context");
        v11.e(str, "name");
        v11.e(intent, "serviceIntent");
        v11.e(dVar, "invalidationTracker");
        v11.e(executor, "executor");
        this.a = str;
        this.b = dVar;
        this.c = executor;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.h = new b();
        this.i = new AtomicBoolean(false);
        c cVar = new c();
        this.j = cVar;
        this.k = new Runnable() { // from class: uh1
            @Override // java.lang.Runnable
            public final void run() {
                e.n(e.this);
            }
        };
        this.l = new Runnable() { // from class: vh1
            @Override // java.lang.Runnable
            public final void run() {
                e.k(e.this);
            }
        };
        l(new a((String[]) dVar.i().keySet().toArray(new String[0])));
        applicationContext.bindService(intent, cVar, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(e eVar) {
        v11.e(eVar, "this$0");
        eVar.b.n(eVar.f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(e eVar) {
        v11.e(eVar, "this$0");
        try {
            androidx.room.c cVar = eVar.g;
            if (cVar != null) {
                eVar.e = cVar.z(eVar.h, eVar.a);
                eVar.b.c(eVar.f());
            }
        } catch (RemoteException e) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
        }
    }

    public final int c() {
        return this.e;
    }

    public final Executor d() {
        return this.c;
    }

    public final d e() {
        return this.b;
    }

    public final d.c f() {
        d.c cVar = this.f;
        if (cVar != null) {
            return cVar;
        }
        v11.r("observer");
        return null;
    }

    public final Runnable g() {
        return this.l;
    }

    public final androidx.room.c h() {
        return this.g;
    }

    public final Runnable i() {
        return this.k;
    }

    public final AtomicBoolean j() {
        return this.i;
    }

    public final void l(d.c cVar) {
        v11.e(cVar, "<set-?>");
        this.f = cVar;
    }

    public final void m(androidx.room.c cVar) {
        this.g = cVar;
    }
}
