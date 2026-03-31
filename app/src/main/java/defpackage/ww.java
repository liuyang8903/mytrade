package defpackage;

import android.animation.LayoutTransition;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import defpackage.ww;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatLinks;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.EnrichMessageTag;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ww extends y02 {
    private static final e.f u = new a();
    private final e2 h;
    private final kd3 i;
    private final DownloadDispatcher j;
    private final ih0 k;
    private final jh0 l;
    private RecyclerView m;
    private ChatDialog n;
    private e21 o;
    private e21 p;
    private e21 q;
    private e21 r;
    private long s;
    private final long t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends e.f {
        a() {
        }

        @Override // androidx.recyclerview.widget.e.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(cl0 cl0Var, cl0 cl0Var2) {
            return Objects.equals(cl0Var, cl0Var2);
        }

        @Override // androidx.recyclerview.widget.e.f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(cl0 cl0Var, cl0 cl0Var2) {
            if (cl0Var.getId() != cl0Var2.getId()) {
                return (cl0Var.n() == 0 || cl0Var2.n() == 0 || cl0Var.n() != cl0Var2.n()) ? false : true;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.e.f
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object c(cl0 cl0Var, cl0 cl0Var2) {
            Bundle bundle = new Bundle();
            if (cl0Var.g() != cl0Var2.g()) {
                d dVar = d.FLAGS;
                bundle.putInt(dVar.name(), dVar.ordinal());
            }
            if (!Objects.equals(cl0Var.e(), cl0Var2.e())) {
                d dVar2 = d.ENRICH_PREVIEW;
                bundle.putInt(dVar2.name(), dVar2.ordinal());
            }
            if (!Objects.equals(cl0Var.b(), cl0Var2.b())) {
                d dVar3 = d.CHAT_USER;
                bundle.putInt(dVar3.name(), dVar3.ordinal());
            }
            if (!Objects.equals(cl0Var.l(), cl0Var2.l())) {
                d dVar4 = d.SEND_STATUS;
                bundle.putInt(dVar4.name(), dVar4.ordinal());
            }
            if (!Objects.equals(cl0Var.k(), cl0Var2.k())) {
                d dVar5 = d.SEEN_STATUS;
                bundle.putInt(dVar5.name(), dVar5.ordinal());
            }
            if (!Objects.equals(cl0Var.h(), cl0Var2.h()) || !Objects.equals(cl0Var.f(), cl0Var2.f())) {
                d dVar6 = d.ATTACHMENT;
                bundle.putInt(dVar6.name(), dVar6.ordinal());
            }
            return !bundle.isEmpty() ? bundle : super.c(cl0Var, cl0Var2);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public abstract class b extends RecyclerView.d0 {
        protected cl0 u;
        protected cl0 v;
        protected View w;
        protected View x;
        protected View y;
        private final TextView z;

        public b(View view) {
            super(view);
            this.w = view.findViewById(ma2.n4);
            this.x = view.findViewById(ma2.C0);
            this.y = view.findViewById(ma2.r4);
            this.z = (TextView) view.findViewById(ma2.B0);
        }

        private void Q(Date date) {
            this.w.setVisibility(date != null ? 0 : 8);
            if (date == null) {
                this.x.setVisibility(8);
            } else {
                this.x.setVisibility(0);
                this.z.setText(fc0.a(date.getTime()));
            }
        }

        private void R(boolean z) {
            if (!z) {
                this.y.setVisibility(8);
            } else {
                this.w.setVisibility(0);
                this.y.setVisibility(0);
            }
        }

        protected abstract void O(cl0 cl0Var, cl0 cl0Var2);

        public void P(cl0 cl0Var, cl0 cl0Var2) {
            this.v = cl0Var2;
            this.u = cl0Var;
            this.w.setVisibility(8);
            Q(cl0Var == null ? new Date(cl0Var2.o()) : !fc0.m(cl0Var.o(), cl0Var2.o()) ? new Date(cl0Var2.o()) : null);
            R(S());
            O(cl0Var, cl0Var2);
        }

        public boolean S() {
            return ww.this.s != -1 && this.v.getId() == ww.this.s;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class c extends b {
        private RecyclerView B;
        private RecyclerView C;
        private g9 D;
        private net.metaquotes.channels.c E;
        private TextView F;
        private TextView G;
        private TextView H;
        private ImageView I;
        private ImageView J;
        private ImageView K;
        private ze L;
        private ue M;
        private ViewStub N;
        private ViewStub O;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements qy1 {
            a() {
            }

            @Override // defpackage.qy1
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(MessageAttachment messageAttachment) {
                if (ww.this.o != null) {
                    ww.this.o.a(messageAttachment);
                }
            }

            @Override // defpackage.qy1
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void a(MessageAttachment messageAttachment) {
                if (ww.this.p != null) {
                    ww.this.p.a(c.this.v);
                }
            }
        }

        public c(View view) {
            super(view);
            Z();
            a0();
        }

        private void Y() {
            j0();
            w03.c(this.G, this.v.i());
            ChatLinks.l(this.G);
            this.H.setText(fc0.b(this.a.getContext(), this.v.o()));
            Integer k = this.v.k();
            this.J.setVisibility(k != null ? 0 : 8);
            if (k != null) {
                this.J.setImageResource(k.intValue());
            }
            Integer l = this.v.l();
            this.K.setVisibility(l != null ? 0 : 8);
            if (l != null) {
                this.K.setImageResource(l.intValue());
            }
            this.K.setColorFilter(i80.c(this.a.getContext(), this.v.m()));
            k0();
            i0();
            this.D.S(this.v.h());
            this.E.S(this.v.f());
            this.B.setVisibility(!this.D.N().isEmpty() ? 0 : 8);
            this.C.setVisibility(this.E.N().isEmpty() ? 8 : 0);
            this.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: yw
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean c0;
                    c0 = ww.c.this.c0(view);
                    return c0;
                }
            });
            this.G.setOnLongClickListener(new View.OnLongClickListener() { // from class: zw
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean d0;
                    d0 = ww.c.this.d0(view);
                    return d0;
                }
            });
        }

        private void Z() {
            RecyclerView recyclerView = (RecyclerView) this.a.findViewById(ma2.m3);
            this.B = recyclerView;
            recyclerView.setItemAnimator(null);
            RecyclerView recyclerView2 = (RecyclerView) this.a.findViewById(ma2.l3);
            this.C = recyclerView2;
            recyclerView2.setItemAnimator(null);
            a aVar = new a();
            this.D = new g9(ww.this.h, ww.this.l, ww.this.i).a0(aVar);
            this.E = new net.metaquotes.channels.c(ww.this.h, ww.this.k, ww.this.j).b0(aVar);
            this.B.setAdapter(this.D);
            this.C.setAdapter(this.E);
        }

        private void a0() {
            this.F = (TextView) this.a.findViewById(ma2.e4);
            this.G = (TextView) this.a.findViewById(ma2.Y3);
            this.H = (TextView) this.a.findViewById(ma2.c4);
            this.I = (ImageView) this.a.findViewById(ma2.y1);
            this.J = (ImageView) this.a.findViewById(ma2.C3);
            this.K = (ImageView) this.a.findViewById(ma2.E3);
            this.N = (ViewStub) this.a.findViewById(ma2.i3);
            this.O = (ViewStub) this.a.findViewById(ma2.c1);
        }

        private boolean b0() {
            cl0 cl0Var = this.u;
            boolean z = cl0Var != null;
            return this.w.getVisibility() == 0 || (cl0Var != null && cl0Var.v()) || !z || (z && (this.u.a() > this.v.a() ? 1 : (this.u.a() == this.v.a() ? 0 : -1)) != 0) || (!z || ((this.v.o() - this.u.o()) > 180000L ? 1 : ((this.v.o() - this.u.o()) == 180000L ? 0 : -1)) > 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean c0(View view) {
            if (ww.this.p != null) {
                ww.this.p.a(this.v);
            }
            return ww.this.p != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean d0(View view) {
            if (ww.this.p != null) {
                ww.this.p.a(this.v);
            }
            return ww.this.p != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e0() {
            if (ww.this.p != null) {
                ww.this.p.a(this.v);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean f0(View view) {
            if (ww.this.p != null) {
                ww.this.p.a(this.v);
            }
            return ww.this.p != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(View view) {
            if (ww.this.r != null) {
                ww.this.r.a(this.v);
            }
        }

        private void i0() {
            EnrichMessageTag d = this.v.d();
            boolean z = d != null && (d.getPreview() != null || TextUtils.isEmpty(d.getTitle()) || TextUtils.isEmpty(d.getDescription()));
            this.O.setVisibility(z ? 0 : 8);
            if (z) {
                ue H = new ue(this.a.getContext(), this.a, ww.this.h).G(new p11() { // from class: xw
                    @Override // defpackage.p11
                    public final void a() {
                        ww.c.this.e0();
                    }
                }).H(ww.this.q);
                this.M = H;
                H.I(this.v.getId(), d, this.v.e());
            }
        }

        private void k0() {
            cl0 j = this.v.j();
            this.N.setVisibility(j != null ? 0 : 8);
            if (j != null) {
                ze t = new ze(this.a.getContext(), this.a, ww.this.h).t();
                this.L = t;
                t.f().setOnLongClickListener(new View.OnLongClickListener() { // from class: ax
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        boolean f0;
                        f0 = ww.c.this.f0(view);
                        return f0;
                    }
                });
                this.L.z(j);
                this.L.l(new View.OnClickListener() { // from class: bx
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ww.c.this.g0(view);
                    }
                });
            }
        }

        @Override // ww.b
        protected void O(cl0 cl0Var, cl0 cl0Var2) {
            Y();
        }

        public void h0() {
            if (ww.this.n != null && ww.this.n.isChannel() && !ww.this.n.hasPermissionModerator()) {
                fn.b(ww.this.n).c(this.I).e();
                return;
            }
            cl0 cl0Var = this.v;
            if (cl0Var == null || cl0Var.b() == null) {
                return;
            }
            fn.c(this.v.b()).c(this.I).e();
        }

        public void j0() {
            boolean b0 = b0();
            this.F.setVisibility(b0 ? 0 : 8);
            this.H.setVisibility(b0 ? 0 : 8);
            this.I.setVisibility(b0 ? 0 : 8);
            if (b0) {
                this.F.setText(this.v.p());
                this.F.setTextColor(this.v.q()[0]);
                h0();
            }
        }

        public void l0(cl0 cl0Var) {
            this.D.S(cl0Var.h());
            this.E.S(cl0Var.f());
        }

        public void m0(cl0 cl0Var) {
            h0();
        }

        public void n0(cl0 cl0Var) {
            i0();
        }

        public void o0(cl0 cl0Var) {
            j0();
        }

        public void p0(cl0 cl0Var) {
            Integer k = cl0Var.k();
            this.J.setVisibility(k != null ? 0 : 8);
            if (k != null) {
                this.J.setImageResource(k.intValue());
            }
        }

        public void q0(cl0 cl0Var) {
            Integer l = cl0Var.l();
            this.K.setVisibility(l != null ? 0 : 8);
            if (l != null) {
                this.K.setImageResource(l.intValue());
            }
            this.K.setColorFilter(i80.c(this.a.getContext(), cl0Var.m()));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum d {
        UNREAD_MARK,
        SEND_STATUS,
        SEEN_STATUS,
        FLAGS,
        ENRICH_PREVIEW,
        CHAT_USER,
        HEADER,
        ATTACHMENT
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class e extends b {
        private final TextView B;

        public e(View view) {
            super(view);
            this.B = (TextView) view.findViewById(ma2.e4);
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.disableTransitionType(2);
            layoutTransition.disableTransitionType(3);
            ((ViewGroup) view).setLayoutTransition(layoutTransition);
        }

        @Override // ww.b
        protected void O(cl0 cl0Var, cl0 cl0Var2) {
            this.B.setText(cl0Var2.p());
        }

        public void T(cl0 cl0Var) {
            this.B.setText(cl0Var.p());
        }
    }

    public ww(long j, e2 e2Var, kd3 kd3Var, DownloadDispatcher downloadDispatcher, ih0 ih0Var, jh0 jh0Var) {
        super(u);
        this.s = -1L;
        this.t = j;
        this.h = e2Var;
        this.i = kd3Var;
        this.j = downloadDispatcher;
        this.k = ih0Var;
        this.l = jh0Var;
        d0();
    }

    private void d0() {
        this.n = this.h.J(this.t);
    }

    public View a0(int i) {
        b y = y(this.m, j(i));
        w(y, i);
        return y.a;
    }

    public cl0 b0(int i) {
        return (cl0) M(i);
    }

    public int c0(long j) {
        for (int i = 0; i < a(); i++) {
            cl0 cl0Var = (cl0) M(i);
            if (cl0Var != null && cl0Var.getId() == j) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void w(b bVar, int i) {
        int i2 = i + 1;
        cl0 cl0Var = i2 < a() ? (cl0) M(i2) : null;
        cl0 cl0Var2 = (cl0) M(i);
        if (cl0Var2 != null) {
            ChatDialog J = this.h.J(this.t);
            this.n = J;
            if (J != null) {
                try {
                    bVar.P(cl0Var, cl0Var2);
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void x(b bVar, int i, List list) {
        cl0 cl0Var = (cl0) M(i);
        ChatDialog J = this.h.J(this.t);
        this.n = J;
        if (cl0Var == null || J == null) {
            return;
        }
        if (list.isEmpty() || !(list.get(0) instanceof Bundle)) {
            w(bVar, i);
            return;
        }
        bVar.v = cl0Var;
        Bundle bundle = (Bundle) list.get(0);
        if (!(bVar instanceof c)) {
            if (bVar instanceof e) {
                e eVar = (e) bVar;
                if (bundle.containsKey(d.CHAT_USER.name())) {
                    eVar.T(cl0Var);
                    return;
                }
                return;
            }
            return;
        }
        c cVar = (c) bVar;
        if (bundle.containsKey(d.FLAGS.name())) {
            cVar.q0(cl0Var);
            cVar.p0(cl0Var);
        }
        if (bundle.containsKey(d.SEEN_STATUS.name())) {
            cVar.p0(cl0Var);
        }
        if (bundle.containsKey(d.SEND_STATUS.name())) {
            cVar.q0(cl0Var);
        }
        if (bundle.containsKey(d.ENRICH_PREVIEW.name())) {
            cVar.n0(cl0Var);
        }
        if (bundle.containsKey(d.CHAT_USER.name())) {
            cVar.m0(cl0Var);
        }
        if (bundle.containsKey(d.HEADER.name())) {
            cVar.o0(cl0Var);
        }
        if (bundle.containsKey(d.ATTACHMENT.name())) {
            cVar.l0(cl0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b y(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i == 2 ? za2.j0 : za2.i0, viewGroup, false);
        return i == 2 ? new e(inflate) : new c(inflate);
    }

    public void h0() {
        int a2 = a();
        if (a2 > 0) {
            L(a2 - 1);
        }
    }

    public ww i0(e21 e21Var) {
        this.o = e21Var;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        cl0 cl0Var = (cl0) L(i);
        return (cl0Var == null || !cl0Var.v()) ? 1 : 2;
    }

    public ww j0(e21 e21Var) {
        this.p = e21Var;
        return this;
    }

    public ww k0(e21 e21Var) {
        this.r = e21Var;
        return this;
    }

    public ww l0(long j) {
        this.s = j;
        return this;
    }

    public ww m0(e21 e21Var) {
        this.q = e21Var;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void v(RecyclerView recyclerView) {
        this.m = recyclerView;
        super.v(recyclerView);
    }
}
