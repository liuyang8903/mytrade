package net.metaquotes.channels;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import defpackage.af2;
import defpackage.e21;
import defpackage.e82;
import defpackage.en;
import defpackage.hf1;
import defpackage.ho1;
import defpackage.ir2;
import defpackage.jb;
import defpackage.l4;
import defpackage.lb3;
import defpackage.le2;
import defpackage.lz;
import defpackage.mr;
import defpackage.qg1;
import defpackage.qo2;
import defpackage.wb;
import defpackage.ym1;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.i0;
import net.metaquotes.channels.w;
import net.metaquotes.channels.y;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class y extends lb3 {
    private final e2 c;
    private final mr d;
    private final hf1 e;
    private final l4 f;
    private final ym1 g;
    private final wb h;
    private final Context i;
    private ChatDialog m;
    private int b = -1;
    private final ho1 j = new ho1();
    private final ho1 k = new ho1();
    private final ir2 l = new ir2();
    private final Runnable n = new Runnable() { // from class: zr
        @Override // java.lang.Runnable
        public final void run() {
            y.this.C();
        }
    };
    private final e82 o = new e82() { // from class: as
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            y.this.D(i, i2, obj);
        }
    };
    private final e82 p = new e82() { // from class: bs
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            y.this.E(i, i2, obj);
        }
    };
    private final e82 q = new e82() { // from class: cs
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            y.this.F(i, i2, obj);
        }
    };
    private final e82 r = new e82() { // from class: ds
        @Override // defpackage.e82
        public final void a(int i, int i2, Object obj) {
            y.this.G(i, i2, obj);
        }
    };
    private final af2 s = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements af2 {
        a() {
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            if (exc instanceof qo2) {
                y.this.l.n(new c.C0120c());
            } else {
                y.this.l.n(new c.a());
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(Integer num) {
            y.this.f.a("Account Delete Success");
            y.this.I();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[le2.a.values().length];
            a = iArr;
            try {
                iArr[le2.a.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[le2.a.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public interface c {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static class a implements c {
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        public static class b implements c {
            private final String a;

            b(String str) {
                this.a = str;
            }

            public String a() {
                return this.a;
            }
        }

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        /* renamed from: net.metaquotes.channels.y$c$c, reason: collision with other inner class name */
        public static class C0120c implements c {
        }
    }

    public y(e2 e2Var, mr mrVar, hf1 hf1Var, l4 l4Var, ym1 ym1Var, wb wbVar, Context context) {
        this.c = e2Var;
        this.d = mrVar;
        this.e = hf1Var;
        this.f = l4Var;
        this.g = ym1Var;
        this.h = wbVar;
        this.i = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(le2 le2Var) {
        int i = b.a[le2Var.f().ordinal()];
        this.j.n(i != 1 ? i != 2 ? le2.g() : le2.b(le2Var.e()) : le2.i(p((List) le2Var.d())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.m = null;
        this.c.L0();
        this.d.b();
        T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        S(i0.a.SUBSCRIBE_SUCCESS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D(int i, int i2, Object obj) {
        if (i == 1) {
            T();
            H(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E(int i, int i2, Object obj) {
        if (i == 1) {
            if (i2 == 31 && (obj instanceof Long)) {
                R(((Long) obj).longValue());
                return;
            }
            return;
        }
        if (i == 35) {
            if (obj instanceof Long) {
                this.k.q(i0.b(i0.a.UPDATE_UNREAD_DIALOG, obj));
                return;
            } else {
                if (obj instanceof PushDialogItem) {
                    this.k.q(i0.b(i0.a.UPDATE_UNREAD_PUSH_DIALOG, obj));
                    return;
                }
                return;
            }
        }
        if (i == 8) {
            if (i2 == 0 && (obj instanceof Integer) && ((Integer) obj).intValue() == -2) {
                this.k.q(i0.a(i0.a.STATE_NEED_LOGIN));
                return;
            } else {
                U();
                return;
            }
        }
        if (i == 10) {
            U();
            return;
        }
        if (i == 9) {
            K();
            return;
        }
        if (i == 25) {
            H(false);
            U();
            return;
        }
        if (i == 14) {
            if (i2 < 0) {
                this.k.q(i0.b(i0.a.UNSUBSCRIBE_ERROR, obj));
                return;
            } else {
                if (obj instanceof ChatDialog) {
                    H(false);
                    S(i0.a.UNSUBSCRIBE_SUCCESS);
                    return;
                }
                return;
            }
        }
        if (i == 23) {
            if (i2 == 1) {
                qg1.a().d(this.n, 2000);
            }
        } else if (i == 26 && (obj instanceof ChatDialog)) {
            H(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(int i, int i2, Object obj) {
        H(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(int i, int i2, Object obj) {
        T();
    }

    private void K() {
        this.k.q(i0.a(i0.a.STATE_UNREGISTERED));
    }

    private void R(long j) {
        this.k.q(i0.b(i0.a.UPDATE_DIALOG_USER, Long.valueOf(j)));
        if (j == this.c.D()) {
            T();
            U();
        }
    }

    private void S(i0.a aVar) {
        this.k.q(i0.a(aVar));
    }

    private List p(List list) {
        return new x().a(list, this.c, this.h, this.i.getResources());
    }

    public void H(boolean z) {
        int i;
        if (z) {
            this.d.b();
        }
        boolean z2 = false;
        boolean z3 = x() && ((i = this.b) == 3 || i == -1);
        if (z3 && y()) {
            z2 = true;
        }
        this.d.a(this.b, z2, z3, new e21() { // from class: es
            @Override // defpackage.e21
            public final void a(Object obj) {
                y.this.A((le2) obj);
            }
        });
    }

    public void I() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: yr
            @Override // java.lang.Runnable
            public final void run() {
                y.this.B();
            }
        });
    }

    public void J(w wVar) {
        if (wVar instanceof w.a) {
            this.c.L(((w.a) wVar).d(), !r3.n());
        }
    }

    public void L() {
        this.f.a("MQL5 Account Delete Servicedesk");
        String d0 = this.c.d0();
        ChatUser E = this.c.E();
        if (E == null) {
            this.s.b(new IllegalArgumentException("Can't open Service Desk Page. ChatUser is Null."));
            return;
        }
        String str = E.login;
        this.l.n(new c.b(this.e.b(Locale.getDefault().getLanguage(), str, SocketChatEngine.x(this.g.get(), d0))));
    }

    public void M() {
        this.e.d(this.s);
    }

    public void N(ChatDialog chatDialog) {
        this.m = chatDialog;
    }

    public y O(int i) {
        this.b = i;
        return this;
    }

    public void P() {
        Publisher.subscribe(1020, this.p);
        Publisher.subscribe(1008, this.q);
        Publisher.subscribe(1030, this.r);
        Publisher.subscribe(1028, this.o);
    }

    public void Q() {
        Publisher.unsubscribe(1020, this.p);
        Publisher.unsubscribe(1008, this.q);
        Publisher.unsubscribe(1030, this.r);
        Publisher.unsubscribe(1028, this.o);
    }

    public void T() {
        this.k.q(i0.a(i0.a.UPDATE_TOOLBAR));
    }

    public void U() {
        if (this.c.K0() == 3) {
            this.k.q(i0.a(i0.a.STATE_OLD_CLIENT));
        }
        if (y()) {
            this.k.q(i0.a(i0.a.STATE_REGISTERED));
        }
    }

    public ChatDialog q() {
        return this.m;
    }

    public jb r(Context context) {
        return en.b(context, this.c, this.c.E());
    }

    public String s() {
        ChatUser E = this.c.E();
        return E == null ? this.c.C() : lz.b(E);
    }

    public ho1 t() {
        return this.j;
    }

    public ho1 u() {
        return this.l;
    }

    public ho1 v() {
        return this.k;
    }

    public boolean w() {
        return this.c.D() != 0;
    }

    public boolean x() {
        return ConnectionState.getState() == 3;
    }

    public boolean y() {
        return this.c.K0() == 1;
    }

    public boolean z() {
        return this.c.K0() == 3 && w();
    }
}
