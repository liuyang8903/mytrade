package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.us0;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class us0 extends m21 {
    private final pq1 e;
    private final pz2 f;
    private final d2 g;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static class a extends RecyclerView.d0 {
        private MessageAttachment u;
        private final ImageView v;
        public ty1 w;

        public a(View view, final pq1 pq1Var) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(c12.c3);
            this.v = imageView;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: ss0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        us0.a.this.Q(pq1Var, view2);
                    }
                });
                imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: ts0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        boolean R;
                        R = us0.a.this.R(pq1Var, view2);
                        return R;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(pq1 pq1Var, View view) {
            MessageAttachment messageAttachment;
            if (pq1Var == null || (messageAttachment = this.u) == null) {
                return;
            }
            pq1Var.b(messageAttachment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean R(pq1 pq1Var, View view) {
            MessageAttachment messageAttachment;
            if (pq1Var == null || (messageAttachment = this.u) == null) {
                return true;
            }
            pq1Var.a(messageAttachment);
            return true;
        }

        public void S(MessageAttachment messageAttachment) {
            this.u = messageAttachment;
        }

        public void T(dg1 dg1Var) {
            Bitmap bitmap;
            this.v.setImageBitmap((dg1Var.c || (bitmap = dg1Var.b) == null) ? null : kf.a(bitmap));
        }
    }

    public us0(pq1 pq1Var, pz2 pz2Var, d2 d2Var) {
        this.e = pq1Var;
        this.f = pz2Var;
        this.g = d2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(MessageAttachment messageAttachment, a aVar, int i, int i2, Object obj) {
        if (i == 17 && (obj instanceof Long) && messageAttachment != null && ((Long) obj).longValue() == messageAttachment.getId() && i2 == 2) {
            aVar.T(X(messageAttachment));
        }
    }

    private dg1 X(MessageAttachment messageAttachment) {
        return this.g.n0(messageAttachment);
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.Q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void P(final a aVar, final MessageAttachment messageAttachment) {
        aVar.S(messageAttachment);
        ty1 ty1Var = aVar.w;
        if (ty1Var != null) {
            Publisher.unsubscribe(1020, ty1Var);
        }
        ty1 ty1Var2 = new ty1() { // from class: rs0
            @Override // defpackage.ty1
            public final void a(int i, int i2, Object obj) {
                us0.this.W(messageAttachment, aVar, i, i2, obj);
            }
        };
        aVar.w = ty1Var2;
        Publisher.subscribe(1020, ty1Var2);
        aVar.T(X(messageAttachment));
        this.f.g(messageAttachment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view, this.e);
    }
}
