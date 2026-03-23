package net.metaquotes.channels;

import android.app.NotificationManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.bf0;
import defpackage.c12;
import defpackage.cf0;
import defpackage.eg1;
import defpackage.f52;
import defpackage.gi1;
import defpackage.gm1;
import defpackage.if2;
import defpackage.iu;
import defpackage.lr1;
import defpackage.ni0;
import defpackage.nz1;
import defpackage.oq1;
import defpackage.p12;
import defpackage.pq1;
import defpackage.pr1;
import defpackage.pz2;
import defpackage.tt1;
import defpackage.ty1;
import defpackage.u02;
import defpackage.v10;
import defpackage.x12;
import defpackage.yp1;
import defpackage.yz2;
import java.util.HashSet;
import java.util.Iterator;
import net.metaquotes.channels.PushMessagesFragment;
import net.metaquotes.channels.e1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class PushMessagesFragment extends x1 {
    private d j1;
    private PushDialogItem k1;
    private RecyclerView l1;
    tt1 m1;
    if2 n1;
    NotificationsBase o1;
    d2 p1;
    pz2 q1;
    cf0 r1;
    lr1 s1;
    DownloadDispatcher t1;
    nz1 u1;
    gm1 v1;
    pr1 w1;
    yz2 x1;
    e1 y1;
    private final e1.a z1 = new e1.a() { // from class: pz1
        @Override // net.metaquotes.channels.e1.a
        public final void a(String str) {
            PushMessagesFragment.this.D3(str);
        }
    };
    private final ty1 A1 = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements ty1 {
        a() {
        }

        @Override // defpackage.ty1
        public void a(int i, int i2, Object obj) {
            if (PushMessagesFragment.this.H() == null) {
                return;
            }
            if (PushMessagesFragment.this.j1 != null) {
                int a = PushMessagesFragment.this.j1.a();
                PushMessagesFragment.this.j1.d0();
                PushMessagesFragment.this.j1.n();
                if (a < PushMessagesFragment.this.j1.a() && PushMessagesFragment.this.l1 != null) {
                    PushMessagesFragment.this.l1.u1(0);
                }
            }
            PushMessagesFragment.this.A2();
            PushMessagesFragment.this.G3(false);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements pq1 {
        b() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(EnrichMessageTag enrichMessageTag) {
            PushMessagesFragment.this.F3(enrichMessageTag);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements f52 {
        final /* synthetic */ ni0 a;

        c(ni0 ni0Var) {
            this.a = ni0Var;
        }

        @Override // defpackage.f52
        public void b(Exception exc) {
            if (PushMessagesFragment.this.y0()) {
                PushMessagesFragment.this.j1.d();
            }
        }

        @Override // defpackage.f52
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            if (PushMessagesFragment.this.y0() && new MiniatureBase().a(eg1.Enrichment, this.a.a(), bArr, this.a.c(), this.a.b())) {
                PushMessagesFragment.this.j1.d();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d extends q0 {
        private int w;
        private PushDialogItem x;

        public d(gi1 gi1Var, tt1 tt1Var, d2 d2Var) {
            super(null, gi1Var, PushMessagesFragment.this.H(), tt1Var, null, d2Var, PushMessagesFragment.this.r1, PushMessagesFragment.this.s1, PushMessagesFragment.this.q1, PushMessagesFragment.this.t1, PushMessagesFragment.this.w1, PushMessagesFragment.this.x1);
            this.w = 0;
        }

        @Override // net.metaquotes.channels.q0
        protected Object S(int i, boolean z) {
            return PushMessagesFragment.this.o1.getByPosition(i, this.x.getGroup());
        }

        @Override // net.metaquotes.channels.q0
        protected boolean U() {
            return PushMessagesFragment.this.S2();
        }

        @Override // net.metaquotes.channels.q0, androidx.recyclerview.widget.RecyclerView.h
        public int a() {
            return this.w;
        }

        public void d0() {
            PushDialogItem pushDialogItem = PushMessagesFragment.this.k1;
            this.x = pushDialogItem;
            if (pushDialogItem != null) {
                this.w = PushMessagesFragment.this.o1.getCountInGroup(pushDialogItem.getGroup());
            } else {
                this.w = 0;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("MESSAGES_FILTER", str);
        this.v1.d(c12.v0, c12.M2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E3(HashSet hashSet) {
        X2(hashSet.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F3(EnrichMessageTag enrichMessageTag) {
        ni0 preview = enrichMessageTag.getPreview();
        if (preview == null) {
            return;
        }
        new bf0().d(enrichMessageTag.getImageUrl(), new c(preview));
    }

    @Override // net.metaquotes.channels.p, net.metaquotes.channels.n
    public void D2(Menu menu, MenuInflater menuInflater) {
        int i = this.o1.total();
        v10 v10Var = new v10(N());
        if (!this.y0.a()) {
            MenuItem add = menu.add(0, c12.r2, 1, x12.L0);
            add.setShowAsAction(2);
            add.setIcon(v10Var.c(u02.z));
        }
        if (i > 0) {
            super.D2(menu, menuInflater);
        }
    }

    public void G3(boolean z) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        View findViewById = s0.findViewById(c12.x0);
        try {
            View findViewById2 = s0.findViewById(c12.b1);
            TextView textView = (TextView) s0.findViewById(c12.c1);
            if (findViewById == null || findViewById2 == null || textView == null) {
                return;
            }
            if (this.j1.a() != 0) {
                findViewById2.setVisibility(8);
                findViewById.setVisibility(0);
            } else {
                textView.setText(z ? x12.R0 : x12.S0);
                findViewById.setVisibility(8);
                findViewById2.setVisibility(0);
            }
        } catch (ClassCastException unused) {
        }
    }

    @Override // net.metaquotes.channels.p
    protected void Q2() {
        HashSet hashSet;
        if (this.j1 == null || this.k1 == null || (hashSet = (HashSet) this.I0.f()) == null) {
            return;
        }
        if (this.j1.a() == hashSet.size()) {
            this.o1.deleteAllInGroup(this.k1.getGroup());
        } else {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                this.o1.delete(((Long) it.next()).longValue());
            }
        }
        this.I0.q(new HashSet());
        this.j1.d0();
        this.j1.n();
        if (this.j1.a() == 0) {
            this.v1.e();
        }
    }

    @Override // net.metaquotes.channels.l, androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.B, viewGroup, false);
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p
    protected boolean T2() {
        HashSet hashSet = (HashSet) this.I0.f();
        return (hashSet == null || this.j1.a() == hashSet.size()) ? false : true;
    }

    @Override // net.metaquotes.channels.p
    protected void U2() {
        d dVar = this.j1;
        if (dVar == null || dVar.a() == 0) {
            return;
        }
        if (T2()) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < this.j1.a(); i++) {
                hashSet.add(Long.valueOf(this.j1.i(i)));
            }
            this.I0.q(hashSet);
        } else {
            this.I0.q(new HashSet());
        }
        this.j1.d0();
        this.j1.n();
    }

    @Override // net.metaquotes.channels.p
    protected boolean W2(boolean z) {
        if (!super.W2(z)) {
            return false;
        }
        this.I0.q(new HashSet());
        d dVar = this.j1;
        if (dVar == null) {
            return true;
        }
        dVar.d0();
        this.j1.n();
        return true;
    }

    @Override // net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public boolean c1(MenuItem menuItem) {
        FragmentActivity H = H();
        if (H == null) {
            return super.c1(menuItem);
        }
        int itemId = menuItem.getItemId();
        if (itemId == c12.t2) {
            H.startSearch(null, false, null, false);
            return true;
        }
        if (itemId == c12.r2) {
            this.n1.c(H());
            return true;
        }
        boolean c1 = super.c1(menuItem);
        this.j1.d0();
        this.j1.n();
        return c1;
    }

    @Override // net.metaquotes.channels.l
    protected iu j3() {
        return this.j1;
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        PushDialogItem pushDialogItem;
        super.l1();
        Bundle L = L();
        String string = L != null ? L.getString("PUSH_GROUP") : null;
        this.k1 = string != null ? this.o1.getGroup(string) : null;
        H();
        PushDialogItem pushDialogItem2 = this.k1;
        if (pushDialogItem2 != null) {
            H2(pushDialogItem2.getTitle());
        } else {
            G2(x12.G1);
        }
        PushDialogItem pushDialogItem3 = this.k1;
        if (pushDialogItem3 != null) {
            nz1.e(pushDialogItem3.getCategory());
        }
        this.u1.q(H());
        Publisher.subscribe(1008, this.A1);
        this.j1.d0();
        this.j1.n();
        if (string != null && (pushDialogItem = this.k1) != null) {
            PushMessage byPosition = this.o1.getByPosition((this.j1.a() - 1) - this.o1.getUnreadCount(pushDialogItem.getGroup()), this.k1.getGroup());
            if (byPosition != null) {
                this.j1.Z(byPosition.getId());
            }
        }
        G3(false);
        A2();
        PushDialogItem pushDialogItem4 = this.k1;
        int unreadCount = pushDialogItem4 != null ? this.o1.getUnreadCount(pushDialogItem4.getGroup()) : 0;
        int a2 = (this.j1.a() - 1) - unreadCount;
        if (unreadCount > 0) {
            this.W0 = unreadCount;
            q3(unreadCount);
        }
        this.l1.m1(a2);
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        nz1.u();
        Publisher.unsubscribe(1008, this.A1);
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.y1.a(this.z1);
        this.l1 = (RecyclerView) view.findViewById(c12.x0);
        d dVar = new d(this.I0, this.m1, this.p1);
        this.j1 = dVar;
        dVar.a0(new b());
        this.l1.setAdapter(this.j1);
        this.j1.d0();
        this.j1.n();
        this.I0.j(t0(), new yp1() { // from class: oz1
            @Override // defpackage.yp1
            public final void d(Object obj) {
                PushMessagesFragment.this.E3((HashSet) obj);
            }
        });
    }

    @Override // net.metaquotes.channels.l
    protected void o3(View view) {
        super.o3(view);
        PushDialogItem pushDialogItem = this.k1;
        if (pushDialogItem != null) {
            this.o1.markCategoryAsRead(pushDialogItem.getGroup());
            FragmentActivity H = H();
            if (H != null) {
                NotificationManager notificationManager = (NotificationManager) H.getSystemService("notification");
                String b2 = nz1.b(this.k1.getCategory());
                if (notificationManager != null) {
                    notificationManager.cancel(b2, 0);
                }
            }
        }
    }

    @Override // net.metaquotes.channels.l
    protected void p3(int i, int i2) {
        if (this.k1 == null) {
            return;
        }
        while (i <= i2) {
            PushMessage byPosition = this.o1.getByPosition(i, this.k1.getGroup());
            if (byPosition != null && byPosition.isNew()) {
                this.o1.markMessageAsRead(byPosition.getId());
                int i3 = this.W0 - 1;
                this.W0 = i3;
                if (i3 == 0) {
                    Publisher.publish(1020, 35, 0, this.k1);
                }
                q3(this.W0);
            }
            i++;
        }
    }
}
