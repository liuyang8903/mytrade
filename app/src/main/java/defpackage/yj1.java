package defpackage;

import android.content.Context;
import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.yj1;
import java.io.File;
import net.metaquotes.channels.ChatDownloadButton;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class yj1 extends c71 {
    private final ih0 e;
    private final e2 f;
    private final DownloadDispatcher g;
    private final b22 h;
    private final qy1 i;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends RecyclerView.d0 {
        private final TextView A;
        private int B;
        private MessageAttachment C;
        private final e82 D;
        private final b22 u;
        private final ih0 v;
        private final e2 w;
        private final DownloadDispatcher x;
        private final ChatDownloadButton y;
        private final TextView z;

        public a(View view, b22 b22Var, final qy1 qy1Var, ih0 ih0Var, e2 e2Var, DownloadDispatcher downloadDispatcher) {
            super(view);
            this.B = Integer.MIN_VALUE;
            this.D = new e82() { // from class: vj1
                @Override // defpackage.e82
                public final void a(int i, int i2, Object obj) {
                    yj1.a.this.T(i, i2, obj);
                }
            };
            this.u = b22Var;
            this.v = ih0Var;
            this.w = e2Var;
            this.x = downloadDispatcher;
            ChatDownloadButton chatDownloadButton = (ChatDownloadButton) view.findViewById(ma2.I0);
            this.y = chatDownloadButton;
            if (chatDownloadButton != null) {
                chatDownloadButton.setDownloadManager(ih0Var);
                chatDownloadButton.setMql5Chat(e2Var);
                chatDownloadButton.setDownloadDispatcher(downloadDispatcher);
                chatDownloadButton.setPermissionManager(b22Var);
            }
            this.z = (TextView) view.findViewById(ma2.j1);
            this.A = (TextView) view.findViewById(ma2.k1);
            view.setOnClickListener(new View.OnClickListener() { // from class: wj1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    yj1.a.this.U(view2);
                }
            });
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: xj1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    boolean V;
                    V = yj1.a.this.V(qy1Var, view2);
                    return V;
                }
            });
        }

        private void S(MessageAttachment messageAttachment) {
            if (messageAttachment == null || messageAttachment.isError() || messageAttachment.isPending()) {
                return;
            }
            if (this.u.b(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, ma2.W2)) {
                if (this.x.i(messageAttachment.getId()) >= 0) {
                    this.w.u(messageAttachment.getId());
                    return;
                }
                File b = this.v.b(messageAttachment);
                if (b != null) {
                    this.w.S(messageAttachment.getId(), messageAttachment.getFileSize(), b);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void T(int i, int i2, Object obj) {
            MessageAttachment messageAttachment;
            if (i != 17 || (messageAttachment = this.C) == null) {
                return;
            }
            X(messageAttachment);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void U(View view) {
            W(this.C);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean V(qy1 qy1Var, View view) {
            MessageAttachment messageAttachment;
            if (qy1Var == null || (messageAttachment = this.C) == null) {
                return true;
            }
            qy1Var.a(messageAttachment);
            return true;
        }

        private void W(MessageAttachment messageAttachment) {
            if (messageAttachment != null) {
                if (messageAttachment.getId() > 0) {
                    S(messageAttachment);
                } else {
                    this.w.u(messageAttachment.getId());
                }
            }
        }

        private void X(MessageAttachment messageAttachment) {
            String str;
            int i = this.x.i(messageAttachment.getId());
            if (i == this.B) {
                this.y.invalidate();
                return;
            }
            this.B = i;
            Context context = this.y.getContext();
            if (messageAttachment.isPending() || this.B >= 0) {
                str = Formatter.formatShortFileSize(context, Math.max(this.B, 0)) + " / " + Formatter.formatShortFileSize(context, messageAttachment.getFileSize());
            } else {
                str = Formatter.formatShortFileSize(context, messageAttachment.getFileSize());
            }
            this.A.setText(str);
            this.y.invalidate();
        }

        public void R(MessageAttachment messageAttachment) {
            Publisher.unsubscribe(1020, this.D);
            Publisher.subscribe(1020, this.D);
            this.C = messageAttachment;
            this.B = Integer.MIN_VALUE;
            this.y.setFile(messageAttachment);
            this.z.setText(messageAttachment.getFileName());
            X(messageAttachment);
        }
    }

    public yj1(b22 b22Var, ih0 ih0Var, qy1 qy1Var, e2 e2Var, DownloadDispatcher downloadDispatcher) {
        this.h = b22Var;
        this.e = ih0Var;
        this.f = e2Var;
        this.i = qy1Var;
        this.g = downloadDispatcher;
    }

    @Override // defpackage.c71
    protected int O(int i) {
        return za2.M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, MessageAttachment messageAttachment) {
        aVar.R(messageAttachment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.c71
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view, this.h, this.i, this.e, this.f, this.g);
    }
}
