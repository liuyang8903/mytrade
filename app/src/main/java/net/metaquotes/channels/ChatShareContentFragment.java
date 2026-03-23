package net.metaquotes.channels;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ax0;
import defpackage.c12;
import defpackage.dx0;
import defpackage.ff;
import defpackage.gm1;
import defpackage.jl1;
import defpackage.n31;
import defpackage.oq1;
import defpackage.p12;
import defpackage.pq1;
import defpackage.sb;
import defpackage.t92;
import defpackage.u02;
import defpackage.x12;
import java.util.ArrayList;
import net.metaquotes.channels.ChatShareContentFragment;
import net.metaquotes.channels.w;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatShareContentFragment extends v1 {
    d2 L0;
    NotificationsBase M0;
    sb N0;
    n31 O0;
    gm1 P0;
    t92 Q0;
    ax0 R0;
    private z S0;
    private Uri T0;
    private String U0;
    private long V0 = -1;
    private int W0 = x12.P1;
    private final pq1 X0 = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements pq1 {
        a() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            if (wVar instanceof w.a) {
                w.a aVar = (w.a) wVar;
                if (ChatShareContentFragment.this.V0 != -1) {
                    ChatShareContentFragment.this.T2(aVar.d());
                } else {
                    ChatShareContentFragment.this.X2(aVar.d());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T2(ChatDialog chatDialog) {
        if (this.L0.k0(this.V0) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        bundle.putLong("forward_message_id", this.V0);
        jl1.a aVar = new jl1.a();
        aVar.g(this.R0.b(), false);
        this.P0.b(this.Q0.a() ? c12.z0 : c12.v0, c12.M2, bundle, aVar.a());
    }

    private void U2() {
        Bundle L = L();
        if (L != null) {
            this.V0 = L.getLong("forward_message_id", -1L);
            this.U0 = L.getString("share_text");
            this.T0 = (Uri) L.getParcelable("share_file_uri");
            this.W0 = this.V0 != -1 ? x12.P : x12.P1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V2() {
        this.P0.e();
    }

    private void W2() {
        ArrayList arrayList = new ArrayList();
        x xVar = new x();
        int Q = this.L0.Q();
        for (int i = 0; i < Q; i++) {
            ChatDialog I = this.L0.I(i);
            if (I != null && I.hasPermissionWriter() && !I.isMql5SystemUser() && !I.isClosed()) {
                arrayList.add(xVar.b(I, this.L0, this.N0, i0()));
            }
        }
        this.S0.S(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(ChatDialog chatDialog) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        if (TextUtils.isEmpty(this.U0)) {
            Uri uri = this.T0;
            if (uri == null) {
                return;
            } else {
                bundle.putParcelable("share_file_uri", uri);
            }
        } else {
            bundle.putString("share_text", this.U0);
        }
        jl1.a aVar = new jl1.a();
        aVar.g(this.R0.b(), false);
        this.P0.b(this.Q0.a() ? c12.z0 : c12.v0, c12.M2, bundle, aVar.a());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(p12.x, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.R0.d()) {
            return;
        }
        G2(this.W0);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        U2();
        if (this.R0.d() && !this.Q0.a()) {
            new ff(H(), R1(), view).X(this.W0).O(u02.j).Q(new dx0() { // from class: ry
                @Override // defpackage.dx0
                public final void a() {
                    ChatShareContentFragment.this.V2();
                }
            });
        }
        z zVar = new z(this.L0, this.M0);
        this.S0 = zVar;
        zVar.i0();
        this.S0.p0(this.X0);
        ((RecyclerView) view.findViewById(c12.o3)).setAdapter(this.S0);
        W2();
    }
}
