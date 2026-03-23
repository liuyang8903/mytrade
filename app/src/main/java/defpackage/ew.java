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
import defpackage.ew;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatLinks;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.EnrichMessageTag;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ew extends ys1 {
    private static final e.f u = new a();
    private final d2 h;
    private final pz2 i;
    private final DownloadDispatcher j;
    private final cf0 k;
    private final df0 l;
    private RecyclerView m;
    private ChatDialog n;
    private sx0 o;
    private sx0 p;
    private sx0 q;
    private sx0 r;
    private long s;
    private final long t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends e.f {
        a() {
        }

        @Override // androidx.recyclerview.widget.e.f
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(pi0 pi0Var, pi0 pi0Var2) {
            return Objects.equals(pi0Var, pi0Var2);
        }

        @Override // androidx.recyclerview.widget.e.f
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(pi0 pi0Var, pi0 pi0Var2) {
            if (pi0Var.getId() != pi0Var2.getId()) {
                return (pi0Var.n() == 0 || pi0Var2.n() == 0 || pi0Var.n() != pi0Var2.n()) ? false : true;
            }
            return true;
        }

        @Override // androidx.recyclerview.widget.e.f
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object c(pi0 pi0Var, pi0 pi0Var2) {
            Bundle bundle = new Bundle();
            if (pi0Var.g() != pi0Var2.g()) {
                d dVar = d.FLAGS;
                bundle.putInt(dVar.name(), dVar.ordinal());
            }
            if (!Objects.equals(pi0Var.e(), pi0Var2.e())) {
                d dVar2 = d.ENRICH_PREVIEW;
                bundle.putInt(dVar2.name(), dVar2.ordinal());
            }
            if (!Objects.equals(pi0Var.b(), pi0Var2.b())) {
                d dVar3 = d.CHAT_USER;
                bundle.putInt(dVar3.name(), dVar3.ordinal());
            }
            if (!Objects.equals(pi0Var.l(), pi0Var2.l())) {
                d dVar4 = d.SEND_STATUS;
                bundle.putInt(dVar4.name(), dVar4.ordinal());
            }
            if (!Objects.equals(pi0Var.k(), pi0Var2.k())) {
                d dVar5 = d.SEEN_STATUS;
                bundle.putInt(dVar5.name(), dVar5.ordinal());
            }
            if (!Objects.equals(pi0Var.h(), pi0Var2.h()) || !Objects.equals(pi0Var.f(), pi0Var2.f())) {
                d dVar6 = d.ATTACHMENT;
                bundle.putInt(dVar6.name(), dVar6.ordinal());
            }
            return !bundle.isEmpty() ? bundle : super.c(pi0Var, pi0Var2);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public abstract class b extends RecyclerView.d0 {
        protected pi0 u;
        protected pi0 v;
        protected View w;
        protected View x;
        protected View y;
        private final TextView z;

        public b(View view) {
            super(view);
            this.w = view.findViewById(c12.t4);
            this.x = view.findViewById(c12.F0);
            this.y = view.findViewById(c12.x4);
            this.z = (TextView) view.findViewById(c12.E0);
        }

        private void Q(Date date) {
            this.w.setVisibility(date != null ? 0 : 8);
            if (date == null) {
                this.x.setVisibility(8);
            } else {
                this.x.setVisibility(0);
                this.z.setText(ha0.a(date.getTime()));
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

        protected abstract void O(pi0 pi0Var, pi0 pi0Var2);

        public void P(pi0 pi0Var, pi0 pi0Var2) {
            this.v = pi0Var2;
            this.u = pi0Var;
            this.w.setVisibility(8);
            Q(pi0Var == null ? new Date(pi0Var2.o()) : !ha0.m(pi0Var.o(), pi0Var2.o()) ? new Date(pi0Var2.o()) : null);
            R(S());
            O(pi0Var, pi0Var2);
        }

        public boolean S() {
            return ew.this.s != -1 && this.v.getId() == ew.this.s;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class c extends b {
        private RecyclerView B;
        private RecyclerView C;
        private j9 D;
        private net.metaquotes.channels.c E;
        private TextView F;
        private TextView G;
        private TextView H;
        private ImageView I;
        private ImageView J;
        private ImageView K;
        private re L;
        private me M;
        private ViewStub N;
        private ViewStub O;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements pq1 {
            a() {
            }

            @Override // defpackage.pq1
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void b(MessageAttachment messageAttachment) {
                if (ew.this.o != null) {
                    ew.this.o.a(messageAttachment);
                }
            }

            @Override // defpackage.pq1
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public void a(MessageAttachment messageAttachment) {
                if (ew.this.p != null) {
                    ew.this.p.a(c.this.v);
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
            uo2.c(this.G, this.v.i());
            ChatLinks.l(this.G);
            this.H.setText(ha0.b(this.a.getContext(), this.v.o()));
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
            this.K.setColorFilter(c70.c(this.a.getContext(), this.v.m()));
            k0();
            i0();
            this.D.S(this.v.h());
            this.E.S(this.v.f());
            this.B.setVisibility(!this.D.N().isEmpty() ? 0 : 8);
            this.C.setVisibility(this.E.N().isEmpty() ? 8 : 0);
            this.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: gw
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean c0;
                    c0 = ew.c.this.c0(view);
                    return c0;
                }
            });
            this.G.setOnLongClickListener(new View.OnLongClickListener() { // from class: hw
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean d0;
                    d0 = ew.c.this.d0(view);
                    return d0;
                }
            });
        }

        private void Z() {
            RecyclerView recyclerView = (RecyclerView) this.a.findViewById(c12.r3);
            this.B = recyclerView;
            recyclerView.setItemAnimator(null);
            RecyclerView recyclerView2 = (RecyclerView) this.a.findViewById(c12.q3);
            this.C = recyclerView2;
            recyclerView2.setItemAnimator(null);
            a aVar = new a();
            this.D = new j9(ew.this.h, ew.this.l, ew.this.i).a0(aVar);
            this.E = new net.metaquotes.channels.c(ew.this.h, ew.this.k, ew.this.j).b0(aVar);
            this.B.setAdapter(this.D);
            this.C.setAdapter(this.E);
        }

        private void a0() {
            this.F = (TextView) this.a.findViewById(c12.k4);
            this.G = (TextView) this.a.findViewById(c12.e4);
            this.H = (TextView) this.a.findViewById(c12.i4);
            this.I = (ImageView) this.a.findViewById(c12.D1);
            this.J = (ImageView) this.a.findViewById(c12.I3);
            this.K = (ImageView) this.a.findViewById(c12.K3);
            this.N = (ViewStub) this.a.findViewById(c12.n3);
            this.O = (ViewStub) this.a.findViewById(c12.h1);
        }

        private boolean b0() {
            pi0 pi0Var = this.u;
            boolean z = pi0Var != null;
            return this.w.getVisibility() == 0 || (pi0Var != null && pi0Var.v()) || !z || (z && (this.u.a() > this.v.a() ? 1 : (this.u.a() == this.v.a() ? 0 : -1)) != 0) || (!z || ((this.v.o() - this.u.o()) > 180000L ? 1 : ((this.v.o() - this.u.o()) == 180000L ? 0 : -1)) > 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean c0(View view) {
            if (ew.this.p != null) {
                ew.this.p.a(this.v);
            }
            return ew.this.p != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean d0(View view) {
            if (ew.this.p != null) {
                ew.this.p.a(this.v);
            }
            return ew.this.p != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e0() {
            if (ew.this.p != null) {
                ew.this.p.a(this.v);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean f0(View view) {
            if (ew.this.p != null) {
                ew.this.p.a(this.v);
            }
            return ew.this.p != null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g0(View view) {
            if (ew.this.r != null) {
                ew.this.r.a(this.v);
            }
        }

        private void i0() {
            EnrichMessageTag d = this.v.d();
            boolean z = d != null && (d.getPreview() != null || TextUtils.isEmpty(d.getTitle()) || TextUtils.isEmpty(d.getDescription()));
            this.O.setVisibility(z ? 0 : 8);
            if (z) {
                me H = new me(this.a.getContext(), this.a, ew.this.h).G(new dx0() { // from class: fw
                    @Override // defpackage.dx0
                    public final void a() {
                        ew.c.this.e0();
                    }
                }).H(ew.this.q);
                this.M = H;
                H.I(this.v.getId(), d, this.v.e());
            }
        }

        private void k0() {
            pi0 j = this.v.j();
            this.N.setVisibility(j != null ? 0 : 8);
            if (j != null) {
                re t = new re(this.a.getContext(), this.a, ew.this.h).t();
                this.L = t;
                t.f().setOnLongClickListener(new View.OnLongClickListener() { // from class: iw
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        boolean f0;
                        f0 = ew.c.this.f0(view);
                        return f0;
                    }
                });
                this.L.z(j);
                this.L.l(new View.OnClickListener() { // from class: jw
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ew.c.this.g0(view);
                    }
                });
            }
        }

        @Override // ew.b
        protected void O(pi0 pi0Var, pi0 pi0Var2) {
            Y();
        }

        public void h0() {
            if (ew.this.n != null && ew.this.n.isChannel() && !ew.this.n.hasPermissionModerator()) {
                nm.b(ew.this.n).c(this.I).e();
                return;
            }
            pi0 pi0Var = this.v;
            if (pi0Var == null || pi0Var.b() == null) {
                return;
            }
            nm.c(this.v.b()).c(this.I).e();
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

        public void l0(pi0 pi0Var) {
            this.D.S(pi0Var.h());
            this.E.S(pi0Var.f());
        }

        public void m0(pi0 pi0Var) {
            h0();
        }

        public void n0(pi0 pi0Var) {
            i0();
        }

        public void o0(pi0 pi0Var) {
            j0();
        }

        public void p0(pi0 pi0Var) {
            Integer k = pi0Var.k();
            this.J.setVisibility(k != null ? 0 : 8);
            if (k != null) {
                this.J.setImageResource(k.intValue());
            }
        }

        public void q0(pi0 pi0Var) {
            Integer l = pi0Var.l();
            this.K.setVisibility(l != null ? 0 : 8);
            if (l != null) {
                this.K.setImageResource(l.intValue());
            }
            this.K.setColorFilter(c70.c(this.a.getContext(), pi0Var.m()));
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public class e extends b {
        private final TextView B;

        public e(View view) {
            super(view);
            this.B = (TextView) view.findViewById(c12.k4);
            LayoutTransition layoutTransition = new LayoutTransition();
            layoutTransition.disableTransitionType(2);
            layoutTransition.disableTransitionType(3);
            ((ViewGroup) view).setLayoutTransition(layoutTransition);
        }

        @Override // ew.b
        protected void O(pi0 pi0Var, pi0 pi0Var2) {
            this.B.setText(pi0Var2.p());
        }

        public void T(pi0 pi0Var) {
            this.B.setText(pi0Var.p());
        }
    }

    public ew(long j, d2 d2Var, pz2 pz2Var, DownloadDispatcher downloadDispatcher, cf0 cf0Var, df0 df0Var) {
        super(u);
        this.s = -1L;
        this.t = j;
        this.h = d2Var;
        this.i = pz2Var;
        this.j = downloadDispatcher;
        this.k = cf0Var;
        this.l = df0Var;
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

    public pi0 b0(int i) {
        return (pi0) M(i);
    }

    public int c0(long j) {
        for (int i = 0; i < a(); i++) {
            pi0 pi0Var = (pi0) M(i);
            if (pi0Var != null && pi0Var.getId() == j) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public void w(b bVar, int i) {
        int i2 = i + 1;
        pi0 pi0Var = i2 < a() ? (pi0) M(i2) : null;
        pi0 pi0Var2 = (pi0) M(i);
        if (pi0Var2 != null) {
            ChatDialog J = this.h.J(this.t);
            this.n = J;
            if (J != null) {
                try {
                    bVar.P(pi0Var, pi0Var2);
                } catch (IllegalArgumentException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void x(b bVar, int i, List list) {
        pi0 pi0Var = (pi0) M(i);
        ChatDialog J = this.h.J(this.t);
        this.n = J;
        if (pi0Var == null || J == null) {
            return;
        }
        if (list.isEmpty() || !(list.get(0) instanceof Bundle)) {
            w(bVar, i);
            return;
        }
        bVar.v = pi0Var;
        Bundle bundle = (Bundle) list.get(0);
        if (!(bVar instanceof c)) {
            if (bVar instanceof e) {
                e eVar = (e) bVar;
                if (bundle.containsKey(d.CHAT_USER.name())) {
                    eVar.T(pi0Var);
                    return;
                }
                return;
            }
            return;
        }
        c cVar = (c) bVar;
        if (bundle.containsKey(d.FLAGS.name())) {
            cVar.q0(pi0Var);
            cVar.p0(pi0Var);
        }
        if (bundle.containsKey(d.SEEN_STATUS.name())) {
            cVar.p0(pi0Var);
        }
        if (bundle.containsKey(d.SEND_STATUS.name())) {
            cVar.q0(pi0Var);
        }
        if (bundle.containsKey(d.ENRICH_PREVIEW.name())) {
            cVar.n0(pi0Var);
        }
        if (bundle.containsKey(d.CHAT_USER.name())) {
            cVar.m0(pi0Var);
        }
        if (bundle.containsKey(d.HEADER.name())) {
            cVar.o0(pi0Var);
        }
        if (bundle.containsKey(d.ATTACHMENT.name())) {
            cVar.l0(pi0Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public b y(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i == 2 ? p12.k0 : p12.j0, viewGroup, false);
        return i == 2 ? new e(inflate) : new c(inflate);
    }

    public void h0() {
        int a2 = a();
        if (a2 > 0) {
            L(a2 - 1);
        }
    }

    public ew i0(sx0 sx0Var) {
        this.o = sx0Var;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        pi0 pi0Var = (pi0) L(i);
        return (pi0Var == null || !pi0Var.v()) ? 1 : 2;
    }

    public ew j0(sx0 sx0Var) {
        this.p = sx0Var;
        return this;
    }

    public ew k0(sx0 sx0Var) {
        this.r = sx0Var;
        return this;
    }

    public ew l0(long j) {
        this.s = j;
        return this;
    }

    public ew m0(sx0 sx0Var) {
        this.q = sx0Var;
        return this;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void v(RecyclerView recyclerView) {
        super.v(this.m);
        this.m = recyclerView;
    }
}
