package com.google.android.material.datepicker;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.h;
import defpackage.ya2;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class q extends RecyclerView.h {
    private final h d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements View.OnClickListener {
        final /* synthetic */ int m;

        a(int i) {
            this.m = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.this.d.H2(q.this.d.x2().f(Month.e(this.m, q.this.d.z2().n)));
            q.this.d.I2(h.l.DAY);
            q.this.d.G2();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b extends RecyclerView.d0 {
        final TextView u;

        b(TextView textView) {
            super(textView);
            this.u = textView;
        }
    }

    q(h hVar) {
        this.d = hVar;
    }

    private View.OnClickListener J(int i) {
        return new a(i);
    }

    int K(int i) {
        return i - this.d.x2().l().o;
    }

    int L(int i) {
        return this.d.x2().l().o + i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: M, reason: merged with bridge method [inline-methods] */
    public void w(b bVar, int i) {
        int L = L(i);
        bVar.u.setText(String.format(Locale.getDefault(), "%d", Integer.valueOf(L)));
        TextView textView = bVar.u;
        textView.setContentDescription(f.k(textView.getContext(), L));
        com.google.android.material.datepicker.b y2 = this.d.y2();
        Calendar p = p.p();
        com.google.android.material.datepicker.a aVar = p.get(1) == L ? y2.f : y2.d;
        Iterator it = this.d.A2().b0().iterator();
        while (it.hasNext()) {
            p.setTimeInMillis(((Long) it.next()).longValue());
            if (p.get(1) == L) {
                aVar = y2.e;
            }
        }
        aVar.d(bVar.u);
        bVar.u.setSelected(aVar == y2.e);
        bVar.u.setOnClickListener(J(L));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* renamed from: N, reason: merged with bridge method [inline-methods] */
    public b y(ViewGroup viewGroup, int i) {
        return new b((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(ya2.A, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int a() {
        return this.d.x2().m();
    }
}
