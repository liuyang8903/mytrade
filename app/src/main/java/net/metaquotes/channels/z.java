package net.metaquotes.channels;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.c71;
import defpackage.ea2;
import defpackage.fc0;
import defpackage.fn;
import defpackage.hb2;
import defpackage.ma2;
import defpackage.n82;
import defpackage.ow2;
import defpackage.qy1;
import defpackage.w03;
import defpackage.x11;
import defpackage.za2;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import net.metaquotes.channels.helpers.swipe.SwipeRevealLayout;
import net.metaquotes.channels.w;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class z extends c71 {
    private final e2 e;
    private final NotificationsBase f;
    private final net.metaquotes.channels.helpers.swipe.a g;
    private ow2 h;
    private qy1 i;
    private x11 j;
    private w k;
    private boolean l;
    private boolean m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a extends e {
        public a(View view) {
            super(view);
        }

        private void V(w.a aVar) {
            d0(aVar);
            R(aVar);
            this.u.setSelected(z.this.j0(aVar));
            this.B.setVisibility(8);
            this.E.setVisibility(aVar.o() ? 0 : 8);
            this.D.setVisibility(aVar.o() ? 8 : 0);
            if (aVar.o()) {
                this.C.setVisibility(0);
                this.C.setText(!TextUtils.isEmpty(aVar.c()) ? aVar.c() : this.a.getContext().getString(hb2.U));
                this.E.setText(X(aVar.k()));
            } else {
                w03.c(this.C, aVar.f());
                if (aVar.l() == 2 && !TextUtils.isEmpty(aVar.j()) && !TextUtils.isEmpty(aVar.f()) && aVar.i() == 0) {
                    w03.c(this.B, aVar.j() + ": ");
                }
                Q(aVar.g());
            }
            b0(aVar.d());
            e0(aVar);
            this.a.setId(!aVar.o() ? ma2.A4 : ma2.B4);
        }

        private boolean W(w.a aVar, List list) {
            if (list.get(0) == b.ICON) {
                b0(aVar.d());
                return true;
            }
            if (list.get(0) == b.USER) {
                R(aVar);
                b0(aVar.d());
                return true;
            }
            if (list.get(0) == b.UNREAD_MARK) {
                e0(aVar);
                return true;
            }
            if (list.get(0) != b.SELECT) {
                return false;
            }
            c0(aVar);
            return true;
        }

        private String X(int i) {
            if (i >= 1000) {
                double d = i;
                int log = (int) (Math.log(d) / Math.log(1000.0d));
                return String.format(Locale.US, "%.1f %c", Double.valueOf(d / Math.pow(1000.0d, log)), Character.valueOf("kMGTPE".charAt(log - 1)));
            }
            return "" + i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Y(w.a aVar, View view) {
            z.this.g.e(String.valueOf(aVar.e()));
            if (z.this.j != null) {
                z.this.j.c(aVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Z(w.a aVar, View view) {
            z.this.g.e(String.valueOf(aVar.e()));
            if (z.this.j != null) {
                z.this.j.b(aVar);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a0(w.a aVar, View view) {
            z.this.g.e(String.valueOf(aVar.e()));
            if (z.this.j != null) {
                z.this.j.a(aVar);
            }
        }

        private void b0(ChatDialog chatDialog) {
            fn.b(chatDialog).c(this.w).e();
        }

        private void d0(final w.a aVar) {
            if (z.this.h == null) {
                return;
            }
            z.this.g.d((SwipeRevealLayout) this.a, String.valueOf(aVar.e()));
            int i = 8;
            this.x.setVisibility(z.this.h.c() ? 0 : 8);
            this.z.setVisibility((!z.this.h.a() || aVar.o()) ? 8 : 0);
            FrameLayout frameLayout = this.y;
            if (z.this.h.b() && !aVar.o()) {
                i = 0;
            }
            frameLayout.setVisibility(i);
            this.x.setOnClickListener(new View.OnClickListener() { // from class: js
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z.a.this.Y(aVar, view);
                }
            });
            this.z.setOnClickListener(new View.OnClickListener() { // from class: ks
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z.a.this.Z(aVar, view);
                }
            });
            this.y.setOnClickListener(new View.OnClickListener() { // from class: ls
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z.a.this.a0(aVar, view);
                }
            });
        }

        private void e0(w.a aVar) {
            this.v.setVisibility(8);
            if (!z.this.m || z.this.e == null || aVar == null || aVar.o()) {
                return;
            }
            this.v.c(z.this.e.J(aVar.e()), z.this.e.D(), true);
        }

        @Override // net.metaquotes.channels.z.e
        public void O(w wVar) {
            V((w.a) wVar);
        }

        @Override // net.metaquotes.channels.z.e
        public boolean P(w wVar, List list) {
            return W((w.a) wVar, list);
        }

        public void c0(w.a aVar) {
            this.u.setSelected(z.this.j0(aVar));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum b {
        ICON,
        USER,
        UNREAD_MARK,
        SELECT
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class c extends e {
        public c(View view) {
            super(view);
        }

        private boolean U(w.b bVar, List list) {
            if (list.get(0) == b.UNREAD_MARK) {
                Y(bVar);
                return true;
            }
            if (list.get(0) != b.SELECT) {
                return false;
            }
            W(bVar);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void V(w.b bVar, View view) {
            z.this.g.e(bVar.f());
            if (z.this.j != null) {
                z.this.j.b(bVar);
            }
        }

        private void X(final w.b bVar) {
            if (z.this.h == null) {
                return;
            }
            z.this.g.d((SwipeRevealLayout) this.a, bVar.f());
            this.x.setVisibility(8);
            this.y.setVisibility(8);
            this.z.setVisibility(z.this.h.a() ? 0 : 8);
            this.z.setOnClickListener(new View.OnClickListener() { // from class: ms
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    z.c.this.V(bVar, view);
                }
            });
        }

        @Override // net.metaquotes.channels.z.e
        public void O(w wVar) {
            T((w.b) wVar);
        }

        @Override // net.metaquotes.channels.z.e
        public boolean P(w wVar, List list) {
            return U((w.b) wVar, list);
        }

        public void T(w.b bVar) {
            X(bVar);
            this.u.setSelected(z.this.j0(bVar));
            w03.c(this.A, bVar.f());
            w03.a(this.A, null);
            w03.c(this.C, bVar.e().getText());
            this.B.setVisibility(8);
            this.F.setVisibility(8);
            this.G.setVisibility(8);
            this.E.setVisibility(8);
            fn.a(n82.a(bVar.c())).c(this.w).e();
            Y(bVar);
            Q(bVar.e().getTs());
            this.a.setId(ma2.A4);
        }

        public void W(w.b bVar) {
            this.u.setSelected(z.this.j0(bVar));
        }

        public void Y(w.b bVar) {
            this.v.b(z.this.f.getUnreadCount(bVar.d()), true);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class d extends e {
        private final TextView H;

        public d(View view) {
            super(view);
            this.H = (TextView) view.findViewById(ma2.e4);
            view.setId(ma2.C4);
        }

        private void S(w.c cVar) {
            w03.b(this.H, Integer.valueOf(cVar.c()));
        }

        @Override // net.metaquotes.channels.z.e
        public void O(w wVar) {
            S((w.c) wVar);
        }

        @Override // net.metaquotes.channels.z.e
        public boolean P(w wVar, List list) {
            return false;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static abstract class e extends RecyclerView.d0 {
        protected final TextView A;
        protected final TextView B;
        protected final TextView C;
        protected final TextView D;
        protected final TextView E;
        protected final ImageView F;
        protected final ImageView G;
        protected final View u;
        protected final ChatDialogStateView v;
        protected final ImageView w;
        protected final FrameLayout x;
        protected final FrameLayout y;
        protected final FrameLayout z;

        public e(View view) {
            super(view);
            this.u = view.findViewById(ma2.m1);
            this.w = (ImageView) view.findViewById(ma2.y1);
            this.A = (TextView) view.findViewById(ma2.e4);
            this.B = (TextView) view.findViewById(ma2.l);
            this.C = (TextView) view.findViewById(ma2.Y3);
            this.D = (TextView) view.findViewById(ma2.c4);
            this.E = (TextView) view.findViewById(ma2.O3);
            this.v = (ChatDialogStateView) view.findViewById(ma2.g2);
            this.F = (ImageView) view.findViewById(ma2.w1);
            this.G = (ImageView) view.findViewById(ma2.x1);
            this.x = (FrameLayout) view.findViewById(ma2.o4);
            this.y = (FrameLayout) view.findViewById(ma2.y2);
            this.z = (FrameLayout) view.findViewById(ma2.D0);
        }

        public abstract void O(w wVar);

        public abstract boolean P(w wVar, List list);

        protected void Q(long j) {
            this.D.setVisibility(j > 0 ? 0 : 8);
            if (j > 0) {
                Date date = new Date(j);
                this.D.setText(fc0.l(date) ? fc0.b(this.a.getContext(), j) : fc0.j(date) ? fc0.c(this.a.getContext(), j) : fc0.k(date) ? fc0.d(j) : fc0.a(j));
            }
        }

        public void R(w.a aVar) {
            this.F.setVisibility(aVar.n() ? 0 : 8);
            this.G.setVisibility(aVar.q() ? 0 : 8);
            w03.a(this.A, (aVar.p() && aVar.m()) ? Integer.valueOf(ea2.u) : null);
            w03.c(this.A, aVar.h());
        }
    }

    public z(e2 e2Var, NotificationsBase notificationsBase) {
        net.metaquotes.channels.helpers.swipe.a aVar = new net.metaquotes.channels.helpers.swipe.a();
        this.g = aVar;
        this.l = true;
        this.m = true;
        this.e = e2Var;
        this.f = notificationsBase;
        aVar.h(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j0(w wVar) {
        w wVar2;
        return this.l && (wVar2 = this.k) != null && wVar2.b(wVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k0(w wVar, View view) {
        o0(wVar);
        qy1 qy1Var = this.i;
        if (qy1Var != null) {
            qy1Var.b(wVar);
        }
    }

    private void o0(w wVar) {
        int f0 = f0(this.k);
        int f02 = f0(wVar);
        this.k = wVar;
        if (f0 != -1) {
            p(f0, b.SELECT);
        }
        if (f02 != -1) {
            p(f02, b.SELECT);
        }
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return i == 1 ? za2.g0 : za2.f0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: b0, reason: merged with bridge method [inline-methods] */
    public boolean I(w wVar, w wVar2) {
        return wVar != null && wVar.a(wVar2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: c0, reason: merged with bridge method [inline-methods] */
    public boolean J(w wVar, w wVar2) {
        return wVar != null && wVar.b(wVar2);
    }

    public int d0(long j) {
        List N = N();
        if (N == null || N.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < N.size(); i++) {
            w wVar = (w) N.get(i);
            if ((wVar instanceof w.a) && j == ((w.a) wVar).e()) {
                return i;
            }
        }
        return -1;
    }

    public int e0(long j) {
        List N = N();
        if (N == null || N.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < N.size(); i++) {
            w wVar = (w) N.get(i);
            if ((wVar instanceof w.a) && j == ((w.a) wVar).d().titleUser) {
                return i;
            }
        }
        return -1;
    }

    public int f0(w wVar) {
        if (wVar instanceof w.a) {
            return d0(((w.a) wVar).e());
        }
        if (wVar instanceof w.b) {
            return g0((w.b) wVar);
        }
        return -1;
    }

    public int g0(w.b bVar) {
        List N = N();
        if (N == null || N.isEmpty()) {
            return -1;
        }
        for (int i = 0; i < N.size(); i++) {
            Object obj = N.get(i);
            if (obj instanceof w.b) {
                w.b bVar2 = (w.b) obj;
                if (bVar2.c().equals(bVar.c()) && bVar2.d().equals(bVar.d()) && bVar2.f().equals(bVar.f())) {
                    return i;
                }
            }
        }
        return -1;
    }

    public void h0() {
        this.l = false;
    }

    public void i0() {
        this.m = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        w wVar = (w) M(i);
        if (wVar == null) {
            throw new IndexOutOfBoundsException("Item with position [" + i + "] is not found. Item count: " + a());
        }
        if (wVar instanceof w.c) {
            return 1;
        }
        if (wVar instanceof w.a) {
            return 2;
        }
        if (wVar instanceof w.b) {
            return 3;
        }
        throw new IllegalArgumentException("Unknown item type: " + wVar.getClass());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void P(e eVar, final w wVar) {
        eVar.O(wVar);
        eVar.a.findViewById(ma2.m1).setOnClickListener(new View.OnClickListener() { // from class: is
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                z.this.k0(wVar, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public boolean Q(e eVar, w wVar, List list) {
        if (list.isEmpty()) {
            return false;
        }
        return eVar.P(wVar, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public e R(View view, int i) {
        if (i == 1) {
            return new d(view);
        }
        if (i == 2) {
            return new a(view);
        }
        if (i == 3) {
            return new c(view);
        }
        throw new IllegalArgumentException("Can't create ViewHolder. Unknown view type: " + i);
    }

    public void p0(qy1 qy1Var) {
        this.i = qy1Var;
    }

    public void q0(ow2 ow2Var, x11 x11Var) {
        this.h = ow2Var;
        this.j = x11Var;
    }
}
