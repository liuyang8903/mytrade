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
import defpackage.af2;
import defpackage.al0;
import defpackage.av;
import defpackage.b22;
import defpackage.dm1;
import defpackage.e82;
import defpackage.ea2;
import defpackage.hb2;
import defpackage.hh0;
import defpackage.ho1;
import defpackage.ih0;
import defpackage.kd3;
import defpackage.lz1;
import defpackage.ma2;
import defpackage.oq2;
import defpackage.py1;
import defpackage.pz1;
import defpackage.qy1;
import defpackage.ss1;
import defpackage.td3;
import defpackage.v20;
import defpackage.x82;
import defpackage.za2;
import defpackage.zx1;
import java.util.HashSet;
import java.util.Iterator;
import net.metaquotes.channels.PushMessagesFragment;
import net.metaquotes.channels.f1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class PushMessagesFragment extends y1 {
    private d j1;
    private PushDialogItem k1;
    private RecyclerView l1;
    b22 m1;
    oq2 n1;
    NotificationsBase o1;
    e2 p1;
    kd3 q1;
    ih0 r1;
    lz1 s1;
    DownloadDispatcher t1;
    x82 u1;
    ss1 v1;
    pz1 w1;
    td3 x1;
    f1 y1;
    private final f1.a z1 = new f1.a() { // from class: z82
        @Override // net.metaquotes.channels.f1.a
        public final void a(String str) {
            PushMessagesFragment.this.F3(str);
        }
    };
    private final e82 A1 = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements e82 {
        a() {
        }

        @Override // defpackage.e82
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
            PushMessagesFragment.this.B2();
            PushMessagesFragment.this.I3(false);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements qy1 {
        b() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(EnrichMessageTag enrichMessageTag) {
            PushMessagesFragment.this.H3(enrichMessageTag);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements af2 {
        final /* synthetic */ al0 a;

        c(al0 al0Var) {
            this.a = al0Var;
        }

        @Override // defpackage.af2
        public void b(Exception exc) {
            if (PushMessagesFragment.this.y0()) {
                PushMessagesFragment.this.j1.d();
            }
        }

        @Override // defpackage.af2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            if (PushMessagesFragment.this.y0() && new MiniatureBase().a(dm1.Enrichment, this.a.a(), bArr, this.a.c(), this.a.b())) {
                PushMessagesFragment.this.j1.d();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d extends q0 {
        private int w;
        private PushDialogItem x;

        public d(ho1 ho1Var, b22 b22Var, e2 e2Var) {
            super(null, ho1Var, PushMessagesFragment.this.H(), b22Var, null, e2Var, PushMessagesFragment.this.r1, PushMessagesFragment.this.s1, PushMessagesFragment.this.q1, PushMessagesFragment.this.t1, PushMessagesFragment.this.w1, PushMessagesFragment.this.x1);
            this.w = 0;
        }

        @Override // net.metaquotes.channels.q0
        protected Object S(int i, boolean z) {
            return PushMessagesFragment.this.o1.getByPosition(i, this.x.getGroup());
        }

        @Override // net.metaquotes.channels.q0
        protected boolean U() {
            return PushMessagesFragment.this.U2();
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
    public /* synthetic */ void F3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("MESSAGES_FILTER", str);
        this.v1.d(ma2.s0, ma2.H2, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G3(HashSet hashSet) {
        Z2(hashSet.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H3(EnrichMessageTag enrichMessageTag) {
        al0 preview = enrichMessageTag.getPreview();
        if (preview == null) {
            return;
        }
        new hh0().d(enrichMessageTag.getImageUrl(), new c(preview));
    }

    @Override // net.metaquotes.channels.p, net.metaquotes.channels.n
    public void E2(Menu menu, MenuInflater menuInflater) {
        int i = this.o1.total();
        v20 v20Var = new v20(N());
        if (!this.y0.a()) {
            MenuItem add = menu.add(0, ma2.m2, 1, hb2.L0);
            add.setShowAsAction(2);
            add.setIcon(v20Var.c(ea2.y));
        }
        if (i > 0) {
            super.E2(menu, menuInflater);
        }
    }

    public void I3(boolean z) {
        View s0 = s0();
        if (s0 == null) {
            return;
        }
        View findViewById = s0.findViewById(ma2.u0);
        try {
            View findViewById2 = s0.findViewById(ma2.W0);
            TextView textView = (TextView) s0.findViewById(ma2.X0);
            if (findViewById == null || findViewById2 == null || textView == null) {
                return;
            }
            if (this.j1.a() != 0) {
                findViewById2.setVisibility(8);
                findViewById.setVisibility(0);
            } else {
                textView.setText(z ? hb2.R0 : hb2.S0);
                findViewById.setVisibility(8);
                findViewById2.setVisibility(0);
            }
        } catch (ClassCastException unused) {
        }
    }

    @Override // net.metaquotes.channels.l, androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.A, viewGroup, false);
    }

    @Override // net.metaquotes.channels.p
    protected void S2() {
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

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p
    protected boolean V2() {
        HashSet hashSet = (HashSet) this.I0.f();
        return (hashSet == null || this.j1.a() == hashSet.size()) ? false : true;
    }

    @Override // net.metaquotes.channels.p
    protected void W2() {
        d dVar = this.j1;
        if (dVar == null || dVar.a() == 0) {
            return;
        }
        if (V2()) {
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
    protected boolean Y2(boolean z) {
        if (!super.Y2(z)) {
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
        if (itemId == ma2.o2) {
            H.startSearch(null, false, null, false);
            return true;
        }
        if (itemId == ma2.m2) {
            this.n1.c(H());
            return true;
        }
        boolean c1 = super.c1(menuItem);
        this.j1.d0();
        this.j1.n();
        return c1;
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        PushDialogItem pushDialogItem;
        super.l1();
        Bundle L = L();
        String string = L != null ? L.getString("PUSH_GROUP") : null;
        PushDialogItem group = string != null ? this.o1.getGroup(string) : null;
        this.k1 = group;
        if (group != null) {
            I2(group.getTitle());
        } else {
            H2(hb2.G1);
        }
        PushDialogItem pushDialogItem2 = this.k1;
        if (pushDialogItem2 != null) {
            x82.e(pushDialogItem2.getCategory());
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
        I3(false);
        B2();
        PushDialogItem pushDialogItem3 = this.k1;
        int unreadCount = pushDialogItem3 != null ? this.o1.getUnreadCount(pushDialogItem3.getGroup()) : 0;
        int a2 = (this.j1.a() - 1) - unreadCount;
        if (unreadCount > 0) {
            this.W0 = unreadCount;
            s3(unreadCount);
        }
        this.l1.m1(a2);
    }

    @Override // net.metaquotes.channels.l
    protected av l3() {
        return this.j1;
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        x82.u();
        Publisher.unsubscribe(1008, this.A1);
    }

    @Override // net.metaquotes.channels.l, net.metaquotes.channels.p, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.y1.a(this.z1);
        this.l1 = (RecyclerView) view.findViewById(ma2.u0);
        d dVar = new d(this.I0, this.m1, this.p1);
        this.j1 = dVar;
        dVar.a0(new b());
        this.l1.setAdapter(this.j1);
        this.j1.d0();
        this.j1.n();
        this.I0.j(t0(), new zx1() { // from class: y82
            @Override // defpackage.zx1
            public final void d(Object obj) {
                PushMessagesFragment.this.G3((HashSet) obj);
            }
        });
    }

    @Override // net.metaquotes.channels.l
    protected void q3(View view) {
        super.q3(view);
        PushDialogItem pushDialogItem = this.k1;
        if (pushDialogItem != null) {
            this.o1.markCategoryAsRead(pushDialogItem.getGroup());
            FragmentActivity H = H();
            if (H != null) {
                NotificationManager notificationManager = (NotificationManager) H.getSystemService("notification");
                String b2 = x82.b(this.k1.getCategory());
                if (notificationManager != null) {
                    notificationManager.cancel(b2, 0);
                }
            }
        }
    }

    @Override // net.metaquotes.channels.l
    protected void r3(int i, int i2) {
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
                s3(this.W0);
            }
            i++;
        }
    }
}
