package defpackage;

import android.content.Context;
import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.he1;
import java.io.File;
import net.metaquotes.channels.ChatDownloadButton;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class he1 extends m21 {
    private final cf0 e;
    private final d2 f;
    private final DownloadDispatcher g;
    private final tt1 h;
    private final pq1 i;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends RecyclerView.d0 {
        private final TextView A;
        private int B;
        private MessageAttachment C;
        private final ty1 D;
        private final tt1 u;
        private final cf0 v;
        private final d2 w;
        private final DownloadDispatcher x;
        private final ChatDownloadButton y;
        private final TextView z;

        public a(View view, tt1 tt1Var, final pq1 pq1Var, cf0 cf0Var, d2 d2Var, DownloadDispatcher downloadDispatcher) {
            super(view);
            this.B = Integer.MIN_VALUE;
            this.D = new ty1() { // from class: ee1
                @Override // defpackage.ty1
                public final void a(int i, int i2, Object obj) {
                    he1.a.this.T(i, i2, obj);
                }
            };
            this.u = tt1Var;
            this.v = cf0Var;
            this.w = d2Var;
            this.x = downloadDispatcher;
            ChatDownloadButton chatDownloadButton = (ChatDownloadButton) view.findViewById(c12.N0);
            this.y = chatDownloadButton;
            if (chatDownloadButton != null) {
                chatDownloadButton.setDownloadManager(cf0Var);
                chatDownloadButton.setMql5Chat(d2Var);
                chatDownloadButton.setDownloadDispatcher(downloadDispatcher);
                chatDownloadButton.setPermissionManager(tt1Var);
            }
            this.z = (TextView) view.findViewById(c12.o1);
            this.A = (TextView) view.findViewById(c12.p1);
            view.setOnClickListener(new View.OnClickListener() { // from class: fe1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    he1.a.this.U(view2);
                }
            });
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: ge1
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    boolean V;
                    V = he1.a.this.V(pq1Var, view2);
                    return V;
                }
            });
        }

        private void S(MessageAttachment messageAttachment) {
            if (messageAttachment == null || messageAttachment.isError() || messageAttachment.isPending()) {
                return;
            }
            if (this.u.b(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, c12.b3)) {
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
        public /* synthetic */ boolean V(pq1 pq1Var, View view) {
            MessageAttachment messageAttachment;
            if (pq1Var == null || (messageAttachment = this.C) == null) {
                return true;
            }
            pq1Var.a(messageAttachment);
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

    public he1(tt1 tt1Var, cf0 cf0Var, pq1 pq1Var, d2 d2Var, DownloadDispatcher downloadDispatcher) {
        this.h = tt1Var;
        this.e = cf0Var;
        this.f = d2Var;
        this.i = pq1Var;
        this.g = downloadDispatcher;
    }

    @Override // defpackage.m21
    protected int O(int i) {
        return p12.N;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: T, reason: merged with bridge method [inline-methods] */
    public boolean I(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getFileSize() == messageAttachment2.getFileSize() && (messageAttachment.getFileName() != null && messageAttachment.getFileName().equals(messageAttachment2.getFileName()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public boolean J(MessageAttachment messageAttachment, MessageAttachment messageAttachment2) {
        return messageAttachment.getId() == messageAttachment2.getId();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public void P(a aVar, MessageAttachment messageAttachment) {
        aVar.R(messageAttachment);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.m21
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public a R(View view, int i) {
        return new a(view, this.h, this.i, this.e, this.f, this.g);
    }
}
