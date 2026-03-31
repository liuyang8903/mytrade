package net.metaquotes.channels;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ea2;
import defpackage.h81;
import defpackage.hb2;
import defpackage.m11;
import defpackage.ma2;
import defpackage.of;
import defpackage.p11;
import defpackage.pk2;
import defpackage.py1;
import defpackage.qy1;
import defpackage.rr1;
import defpackage.ss1;
import defpackage.wb;
import defpackage.za2;
import java.util.ArrayList;
import net.metaquotes.channels.ChatShareContentFragment;
import net.metaquotes.channels.w;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatShareContentFragment extends w1 {
    e2 L0;
    NotificationsBase M0;
    wb N0;
    h81 O0;
    ss1 P0;
    pk2 Q0;
    m11 R0;
    private z S0;
    private Uri T0;
    private String U0;
    private long V0 = -1;
    private int W0 = hb2.P1;
    private final qy1 X0 = new a();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(w wVar) {
            if (wVar instanceof w.a) {
                w.a aVar = (w.a) wVar;
                if (ChatShareContentFragment.this.V0 != -1) {
                    ChatShareContentFragment.this.V2(aVar.d());
                } else {
                    ChatShareContentFragment.this.Z2(aVar.d());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2(ChatDialog chatDialog) {
        if (this.L0.k0(this.V0) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chatDialog.id);
        bundle.putLong("forward_message_id", this.V0);
        rr1.a aVar = new rr1.a();
        aVar.g(this.R0.b(), false);
        this.P0.b(this.Q0.a() ? ma2.w0 : ma2.s0, ma2.H2, bundle, aVar.a());
    }

    private void W2() {
        Bundle L = L();
        if (L != null) {
            this.V0 = L.getLong("forward_message_id", -1L);
            this.U0 = L.getString("share_text");
            this.T0 = (Uri) L.getParcelable("share_file_uri");
            this.W0 = this.V0 != -1 ? hb2.P : hb2.P1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X2() {
        this.P0.e();
    }

    private void Y2() {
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
    public void Z2(ChatDialog chatDialog) {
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
        rr1.a aVar = new rr1.a();
        aVar.g(this.R0.b(), false);
        this.P0.b(this.Q0.a() ? ma2.w0 : ma2.s0, ma2.H2, bundle, aVar.a());
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(za2.x, viewGroup, false);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        if (this.R0.d()) {
            return;
        }
        H2(this.W0);
    }

    @Override // net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        W2();
        if (this.R0.d() && !this.Q0.a()) {
            new of(H(), R1(), view).X(this.W0).O(ea2.j).Q(new p11() { // from class: jz
                @Override // defpackage.p11
                public final void a() {
                    ChatShareContentFragment.this.X2();
                }
            });
        }
        z zVar = new z(this.L0, this.M0);
        this.S0 = zVar;
        zVar.i0();
        this.S0.p0(this.X0);
        ((RecyclerView) view.findViewById(ma2.j3)).setAdapter(this.S0);
        Y2();
    }
}
