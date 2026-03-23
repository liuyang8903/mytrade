package net.metaquotes.channels;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import defpackage.bb0;
import defpackage.bg2;
import defpackage.cb0;
import defpackage.f52;
import defpackage.fa1;
import defpackage.fb;
import defpackage.gi1;
import defpackage.mm;
import defpackage.ob1;
import defpackage.od2;
import defpackage.p61;
import defpackage.r4;
import defpackage.r42;
import defpackage.sb;
import defpackage.sx0;
import defpackage.tx2;
import defpackage.ty;
import defpackage.ty1;
import defpackage.uq;
import defpackage.xg1;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.i0;
import net.metaquotes.channels.w;
import net.metaquotes.channels.y;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class y extends tx2 implements cb0 {
    private final d2 o;
    private final uq p;
    private final fa1 q;
    private final r4 r;
    private final xg1 s;
    private final sb t;
    private final Context u;
    private ChatDialog y;
    private int n = -1;
    private final gi1 v = new gi1();
    private final gi1 w = new gi1();
    private final bg2 x = new bg2();
    private final Runnable z = new Runnable() { // from class: hr
        @Override // java.lang.Runnable
        public final void run() {
            y.this.J();
        }
    };
    private final ty1 A = new ty1() { // from class: ir
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            y.this.K(i, i2, obj);
        }
    };
    private final ty1 B = new ty1() { // from class: jr
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            y.this.L(i, i2, obj);
        }
    };
    private final ty1 C = new ty1() { // from class: kr
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            y.this.M(i, i2, obj);
        }
    };
    private final ty1 D = new ty1() { // from class: lr
        @Override // defpackage.ty1
        public final void a(int i, int i2, Object obj) {
            y.this.N(i, i2, obj);
        }
    };
    private final f52 E = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements f52 {
        a() {
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            if (exc instanceof od2) {
                y.this.x.n(new c.C0130c());
            } else {
                y.this.x.n(new c.a());
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Integer num) {
            y.this.r.a("Account Delete Success");
            y.this.P();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r42.a.values().length];
            a = iArr;
            try {
                iArr[r42.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[r42.a.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface c {

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static class a implements c {
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        public static class b implements c {
            private final String a;

            b(String str) {
                this.a = str;
            }

            public String a() {
                return this.a;
            }
        }

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        /* renamed from: net.metaquotes.channels.y$c$c, reason: collision with other inner class name */
        public static class C0130c implements c {
        }
    }

    public y(d2 d2Var, uq uqVar, fa1 fa1Var, r4 r4Var, xg1 xg1Var, sb sbVar, Context context) {
        this.o = d2Var;
        this.p = uqVar;
        this.q = fa1Var;
        this.r = r4Var;
        this.s = xg1Var;
        this.t = sbVar;
        this.u = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(r42 r42Var) {
        int i = b.a[r42Var.f().ordinal()];
        this.v.n(i != 1 ? i != 2 ? r42.g() : r42.b(r42Var.e()) : r42.i(w((List) r42Var.d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        this.y = null;
        this.o.L0();
        this.p.b();
        Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        X(i0.a.SUBSCRIBE_SUCCESS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(int i, int i2, Object obj) {
        if (i == 1) {
            Y();
            O(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(int i, int i2, Object obj) {
        if (i == 1) {
            if (i2 == 31 && (obj instanceof Long)) {
                W(((Long) obj).longValue());
                return;
            }
            return;
        }
        if (i == 35) {
            if (obj instanceof Long) {
                this.w.q(i0.b(i0.a.UPDATE_UNREAD_DIALOG, obj));
                return;
            } else {
                if (obj instanceof PushDialogItem) {
                    this.w.q(i0.b(i0.a.UPDATE_UNREAD_PUSH_DIALOG, obj));
                    return;
                }
                return;
            }
        }
        if (i == 8) {
            if (i2 == 0 && (obj instanceof Integer) && ((Integer) obj).intValue() == -2) {
                this.w.q(i0.a(i0.a.STATE_NEED_LOGIN));
                return;
            } else {
                Z();
                return;
            }
        }
        if (i == 10) {
            Z();
            return;
        }
        if (i == 9) {
            R();
            return;
        }
        if (i == 25) {
            O(false);
            Z();
            return;
        }
        if (i == 14) {
            if (i2 < 0) {
                this.w.q(i0.b(i0.a.UNSUBSCRIBE_ERROR, obj));
                return;
            } else {
                if (obj instanceof ChatDialog) {
                    O(false);
                    X(i0.a.UNSUBSCRIBE_SUCCESS);
                    return;
                }
                return;
            }
        }
        if (i == 23) {
            if (i2 == 1) {
                ob1.a().d(this.z, 2000);
            }
        } else if (i == 26 && (obj instanceof ChatDialog)) {
            O(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(int i, int i2, Object obj) {
        O(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(int i, int i2, Object obj) {
        Y();
    }

    private void R() {
        this.w.q(i0.a(i0.a.STATE_UNREGISTERED));
    }

    private void W(long j) {
        this.w.q(i0.b(i0.a.UPDATE_DIALOG_USER, Long.valueOf(j)));
        if (j == this.o.D()) {
            Y();
            Z();
        }
    }

    private void X(i0.a aVar) {
        this.w.q(i0.a(aVar));
    }

    private List w(List list) {
        return new x().a(list, this.o, this.t, this.u.getResources());
    }

    public gi1 A() {
        return this.v;
    }

    public gi1 B() {
        return this.x;
    }

    public gi1 C() {
        return this.w;
    }

    public boolean D() {
        return this.o.D() != 0;
    }

    public boolean E() {
        return ConnectionState.getState() == 3;
    }

    public boolean F() {
        return this.o.K0() == 1;
    }

    public boolean G() {
        return this.o.K0() == 3 && D();
    }

    public void O(boolean z) {
        int i;
        if (z) {
            this.p.b();
        }
        boolean z2 = false;
        boolean z3 = E() && ((i = this.n) == 3 || i == -1);
        if (z3 && F()) {
            z2 = true;
        }
        this.p.a(this.n, z2, z3, new sx0() { // from class: mr
            @Override // defpackage.sx0
            public final void a(Object obj) {
                y.this.H((r42) obj);
            }
        });
    }

    public void P() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: gr
            @Override // java.lang.Runnable
            public final void run() {
                y.this.I();
            }
        });
    }

    public void Q(w wVar) {
        if (wVar instanceof w.a) {
            this.o.L(((w.a) wVar).d(), !r3.n());
        }
    }

    public void S() {
        this.r.a("MQL5 Account Delete Servicedesk");
        String d0 = this.o.d0();
        ChatUser E = this.o.E();
        if (E == null) {
            this.E.b(new IllegalArgumentException("Can't open Service Desk Page. ChatUser is Null."));
            return;
        }
        String str = E.login;
        this.x.n(new c.b(this.q.b(Locale.getDefault().getLanguage(), str, SocketChatEngine.x(this.s.get(), d0))));
    }

    public void T() {
        this.q.d(this.E);
    }

    public void U(ChatDialog chatDialog) {
        this.y = chatDialog;
    }

    public y V(int i) {
        this.n = i;
        return this;
    }

    public void Y() {
        this.w.q(i0.a(i0.a.UPDATE_TOOLBAR));
    }

    public void Z() {
        if (this.o.K0() == 3) {
            this.w.q(i0.a(i0.a.STATE_OLD_CLIENT));
        }
        if (F()) {
            this.w.q(i0.a(i0.a.STATE_REGISTERED));
        }
    }

    @Override // defpackage.cb0
    public void c(p61 p61Var) {
        bb0.f(this, p61Var);
        Publisher.unsubscribe(1020, this.B);
        Publisher.unsubscribe(1008, this.C);
        Publisher.unsubscribe(1030, this.D);
        Publisher.unsubscribe(1028, this.A);
    }

    @Override // defpackage.cb0
    public void d(p61 p61Var) {
        bb0.e(this, p61Var);
        Publisher.subscribe(1020, this.B);
        Publisher.subscribe(1008, this.C);
        Publisher.subscribe(1030, this.D);
        Publisher.subscribe(1028, this.A);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void e(p61 p61Var) {
        bb0.c(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void g(p61 p61Var) {
        bb0.b(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void j(p61 p61Var) {
        bb0.d(this, p61Var);
    }

    @Override // defpackage.cb0
    public /* synthetic */ void n(p61 p61Var) {
        bb0.a(this, p61Var);
    }

    public ChatDialog x() {
        return this.y;
    }

    public fb y(Context context) {
        return mm.b(context, this.o, this.o.E());
    }

    public String z() {
        ChatUser E = this.o.E();
        return E == null ? this.o.C() : ty.b(E);
    }
}
