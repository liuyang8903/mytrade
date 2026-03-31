package defpackage;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ww0;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ww0 extends c71 {
    private final qy1 e;
    private final kd3 f;
    private final e2 g;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends RecyclerView.d0 {
        private MessageAttachment u;
        private final ImageView v;
        public e82 w;

        public a(View view, final qy1 qy1Var) {
            super(view);
            ImageView imageView = (ImageView) view.findViewById(ma2.X2);
            this.v = imageView;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: uw0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ww0.a.this.Q(qy1Var, view2);
                    }
                });
                imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: vw0
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view2) {
                        boolean R;
                        R = ww0.a.this.R(qy1Var, view2);
                        return R;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void Q(qy1 qy1Var, View view) {
            MessageAttachment messageAttachment;
            if (qy1Var == null || (messageAttachment = this.u) == null) {
                return;
            }
            qy1Var.b(messageAttachment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean R(qy1 qy1Var, View view) {
            MessageAttachment messageAttachment;
            if (qy1Var == null || (messageAttachment = this.u) == null) {
                return true;
            }
            qy1Var.a(messageAttachment);
            return true;
        }

        public void S(MessageAttachment messageAttachment) {
            this.u = messageAttachment;
        }

        public void T(cm1 cm1Var) {
            Bitmap bitmap;
            this.v.setImageBitmap((cm1Var.c || (bitmap = cm1Var.b) == null) ? null : tf.a(bitmap));
        }
    }

    public ww0(qy1 qy1Var, kd3 kd3Var, e2 e2Var) {
        this.e = qy1Var;
        this.f = kd3Var;
        this.g = e2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W(MessageAttachment messageAttachment, a aVar, int i, int i2, Object obj) {
        if (i == 17 && (obj instanceof Long) && messageAttachment != null && ((Long) obj).longValue() == messageAttachment.getId() && i2 == 2) {
            aVar.T(X(messageAttachment));
        }
    }

    private cm1 X(MessageAttachment messageAttachment) {
        return this.g.n0(messageAttachment);
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.P;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void P(final a aVar, final MessageAttachment messageAttachment) {
        aVar.S(messageAttachment);
        e82 e82Var = aVar.w;
        if (e82Var != null) {
            Publisher.unsubscribe(1020, e82Var);
        }
        e82 e82Var2 = new e82() { // from class: tw0
            @Override // defpackage.e82
            public final void a(int i, int i2, Object obj) {
                ww0.this.W(messageAttachment, aVar, i, i2, obj);
            }
        };
        aVar.w = e82Var2;
        Publisher.subscribe(1020, e82Var2);
        aVar.T(X(messageAttachment));
        this.f.g(messageAttachment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view, this.e);
    }
}
