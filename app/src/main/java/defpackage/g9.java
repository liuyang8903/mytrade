package defpackage;

import android.graphics.Bitmap;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.format.Formatter;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.g9;
import java.util.Objects;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class g9 extends c71 {
    private final kd3 e;
    private final e2 f;
    private final jh0 g;
    private qy1 h;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public class a extends RecyclerView.d0 {
        private final ImageView u;
        private final TextView v;
        private final ProgressBar w;

        public a(View view) {
            super(view);
            this.u = (ImageView) view.findViewById(ma2.X2);
            this.v = (TextView) view.findViewById(ma2.I0);
            this.w = (ProgressBar) view.findViewById(ma2.W1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void R(MessageAttachment messageAttachment, View view) {
            BitmapDrawable c = g9.this.e.c(Long.valueOf(messageAttachment.getId()));
            if (c == null) {
                if (messageAttachment.isImage()) {
                    g9.this.e.g(messageAttachment);
                    this.v.setVisibility(8);
                    this.w.setVisibility(0);
                    return;
                }
                return;
            }
            this.w.setVisibility(8);
            this.v.setVisibility(8);
            this.u.setImageBitmap(c.getBitmap());
            if (g9.this.h != null) {
                g9.this.h.b(messageAttachment);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean S(MessageAttachment messageAttachment, View view) {
            if (g9.this.h != null) {
                g9.this.h.a(messageAttachment);
            }
            return g9.this.h != null;
        }

        public void Q(final MessageAttachment messageAttachment) {
            Bitmap bitmap;
            RenderEffect createBlurEffect;
            this.w.setVisibility(8);
            cm1 miniature = messageAttachment.getMiniature();
            if (miniature == null) {
                return;
            }
            Bitmap fullImage = messageAttachment.getFullImage();
            boolean z = fullImage != null && messageAttachment.isImage();
            if (z) {
                bitmap = fullImage;
            } else {
                bitmap = miniature.b;
                if (bitmap == null) {
                    bitmap = null;
                }
            }
            if (!z && !g9.this.g.a() && bitmap != null && miniature.d > 300) {
                bitmap = md.a(bitmap, 300, miniature.e);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                createBlurEffect = RenderEffect.createBlurEffect(15.0f, 15.0f, Shader.TileMode.MIRROR);
                this.u.setRenderEffect(fullImage == null ? createBlurEffect : null);
            }
            this.u.setImageBitmap(bitmap);
            this.v.setVisibility(z ? 8 : 0);
            if (!z) {
                this.v.setText(Formatter.formatShortFileSize(this.a.getContext(), messageAttachment.getFileSize()));
            }
            if (!z && g9.this.g.a()) {
                g9.this.e.g(messageAttachment);
                this.v.setVisibility(8);
            }
            this.a.setOnClickListener(new View.OnClickListener() { // from class: e9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    g9.a.this.R(messageAttachment, view);
                }
            });
            this.a.setOnLongClickListener(new View.OnLongClickListener() { // from class: f9
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    boolean S;
                    S = g9.a.this.S(messageAttachment, view);
                    return S;
                }
            });
        }
    }

    public g9(e2 e2Var, jh0 jh0Var, kd3 kd3Var) {
        this.f = e2Var;
        this.g = jh0Var;
        this.e = kd3Var;
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.P;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && Objects.equals(messageAttachment.getFullImage(), messageAttachment2.getFullImage()) && Objects.equals(messageAttachment.getMiniature(), messageAttachment2.getMiniature()) && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, MessageAttachment messageAttachment) {
        aVar.Q(messageAttachment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view);
    }

    public g9 a0(qy1 qy1Var) {
        this.h = qy1Var;
        return this;
    }
}
