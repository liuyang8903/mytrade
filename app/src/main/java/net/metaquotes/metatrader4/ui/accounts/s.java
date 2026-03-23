package net.metaquotes.metatrader4.ui.accounts;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.m21;
import defpackage.of1;
import defpackage.pq1;
import defpackage.td0;
import defpackage.ug1;
import defpackage.yc2;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.accounts.s;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class s extends m21 {
    private pq1 e;
    private pq1 f;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends c {
        public a(View view) {
            super(view);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public interface b {
        void w(String str);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class c extends RecyclerView.d0 {
        private final TextView u;
        private final TextView v;
        private final ImageView w;
        private final View x;
        private final View y;

        public c(View view) {
            super(view);
            this.u = (TextView) view.findViewById(R.id.server_name);
            this.v = (TextView) view.findViewById(R.id.server_title);
            this.w = (ImageView) view.findViewById(R.id.icon);
            this.x = view.findViewById(R.id.info);
            this.y = view.findViewById(R.id.divider);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X(yc2 yc2Var, View view) {
        pq1 pq1Var = this.f;
        if (pq1Var != null) {
            pq1Var.b(yc2Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y(yc2 yc2Var, View view) {
        pq1 pq1Var = this.e;
        if (pq1Var != null) {
            pq1Var.b(yc2Var);
        }
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return i == 1 ? R.layout.record_server : R.layout.record_servers_disclaimer;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean I(yc2 yc2Var, yc2 yc2Var2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public boolean J(yc2 yc2Var, yc2 yc2Var2) {
        return yc2Var.a().equals(yc2Var2.a());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void P(c cVar, final yc2 yc2Var) {
        if (cVar.u != null) {
            cVar.u.setText(yc2Var.c());
        }
        if (cVar.v != null) {
            cVar.v.setText(yc2Var.a());
        }
        if (cVar.w != null) {
            Bitmap C = ug1.C(yc2Var.b(), false);
            if (C != null) {
                cVar.w.setImageBitmap(C);
            } else {
                cVar.w.setImageResource(R.drawable.ic_server_default);
            }
        }
        if (cVar.y != null) {
            Resources resources = cVar.y.getResources();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) of1.c(1.0f, resources));
            if (cVar.o() + 1 != a()) {
                layoutParams.setMargins((int) of1.c(56.0f, resources), 0, 0, 0);
            }
            cVar.y.setLayoutParams(layoutParams);
        }
        if (cVar.x != null) {
            cVar.x.setVisibility(yc2Var.c().equals("MQDev-Pokemon") ? 8 : 0);
            cVar.x.setOnClickListener(new View.OnClickListener() { // from class: fd2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    s.this.X(yc2Var, view);
                }
            });
        }
        cVar.a.setOnClickListener(new View.OnClickListener() { // from class: gd2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                s.this.Y(yc2Var, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: a0, reason: merged with bridge method [inline-methods] */
    public c R(View view, int i) {
        return i == 2 ? new a(view) : new c(view);
    }

    public void b0(pq1 pq1Var) {
        this.f = pq1Var;
    }

    public void c0(pq1 pq1Var) {
        this.e = pq1Var;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int j(int i) {
        return ((yc2) M(i)) instanceof td0 ? 2 : 1;
    }
}
