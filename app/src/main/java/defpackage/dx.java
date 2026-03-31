package defpackage;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import java.util.ArrayList;
import java.util.Arrays;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatServiceMessage;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.EnrichMessageTag;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.QuoteMessageTag;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dx implements cx {
    private final Context a;
    private final e2 b;
    private final kd3 c;
    private final ih0 d;
    private final DownloadDispatcher e;
    private final long f;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements nv0 {
        final /* synthetic */ long m;

        a(long j) {
            this.m = j;
        }

        @Override // defpackage.nv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public cl0 invoke(n11 n11Var) {
            cl0 cl0Var = new cl0();
            if (n11Var != null) {
                dx.this.j(cl0Var, n11Var);
                if (n11Var instanceof ChatServiceMessage) {
                    dx.this.l(this.m, cl0Var, (ChatServiceMessage) n11Var);
                    return cl0Var;
                }
                if (n11Var instanceof ChatMessage) {
                    dx.this.k(this.m, cl0Var, (ChatMessage) n11Var);
                }
            }
            return cl0Var;
        }
    }

    public dx(Context context, e2 e2Var, kd3 kd3Var, ih0 ih0Var, DownloadDispatcher downloadDispatcher) {
        this.b = e2Var;
        this.a = context;
        this.c = kd3Var;
        this.d = ih0Var;
        this.e = downloadDispatcher;
        this.f = e2Var.D();
    }

    private EnrichMessageTag e(ChatMessage chatMessage) {
        return (EnrichMessageTag) hc1.a(chatMessage.getTags(), EnrichMessageTag.class);
    }

    private Integer f(ChatMessage chatMessage, ChatDialog chatDialog) {
        if (chatMessage.getId() < 0 || chatDialog.totalUsers <= 1 || chatMessage.author != this.b.D()) {
            return null;
        }
        return Integer.valueOf(chatMessage.getId() <= chatDialog.lastSeen ? ea2.l : ea2.m);
    }

    private Integer g(ChatMessage chatMessage) {
        if (chatMessage.isError()) {
            return Integer.valueOf(ea2.q);
        }
        if (chatMessage.isPending()) {
            return Integer.valueOf(ea2.Q);
        }
        return null;
    }

    private int h(ChatMessage chatMessage) {
        return chatMessage.isError() ? t92.m : t92.n;
    }

    private cl0 i(ChatMessage chatMessage) {
        QuoteMessageTag quoteMessageTag = (QuoteMessageTag) hc1.a(chatMessage.getTags(), QuoteMessageTag.class);
        ChatMessage k0 = quoteMessageTag != null ? this.b.k0(quoteMessageTag.getMessageId()) : null;
        if (k0 == null) {
            return null;
        }
        cl0 cl0Var = new cl0();
        j(cl0Var, k0);
        k(k0.dialogId, cl0Var, k0);
        return cl0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(cl0 cl0Var, n11 n11Var) {
        cl0Var.D(n11Var.getId());
        if (n11Var instanceof ChatMessage) {
            ChatMessage chatMessage = (ChatMessage) n11Var;
            cl0Var.y(chatMessage.dialogId);
            cl0Var.K(chatMessage.sendingId);
            cl0Var.w(chatMessage.author);
            cl0Var.F(chatMessage.payload);
            cl0Var.M(chatMessage.time);
            cl0Var.C(chatMessage.flags);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j, cl0 cl0Var, ChatMessage chatMessage) {
        BitmapDrawable c;
        ChatDialog J = this.b.J(j);
        if (J == null) {
            return;
        }
        ChatUser l1 = this.b.l1(chatMessage.author);
        cl0Var.x(l1);
        cl0Var.t(chatMessage.author == this.f);
        String b = lz.b(l1);
        cl0Var.N(J.isChannel() ? lf0.a(J) : b);
        if (J.isChannel()) {
            b = lf0.a(J);
        }
        cl0Var.O(ChatUser.generateAvatar(b));
        cl0Var.F(chatMessage.payload);
        cl0Var.H(f(chatMessage, J));
        cl0Var.I(g(chatMessage));
        cl0Var.J(h(chatMessage));
        cl0Var.G(i(chatMessage));
        EnrichMessageTag e = e(chatMessage);
        if (e != null) {
            cl0Var.z(e);
            al0 preview = e.getPreview();
            if (preview != null && (c = this.c.c(Arrays.toString(preview.a()))) != null) {
                cl0Var.A(c.getBitmap());
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (MessageAttachment messageAttachment : chatMessage.getAttachments()) {
            if (messageAttachment != null) {
                if (messageAttachment.isImage()) {
                    messageAttachment.setMiniature(this.b.n0(messageAttachment));
                    BitmapDrawable c2 = this.c.c(Long.valueOf(messageAttachment.getId()));
                    if (c2 != null && c2.getBitmap() != null) {
                        messageAttachment.setFullImage(c2.getBitmap());
                    }
                    arrayList.add(messageAttachment);
                } else {
                    int i = this.e.i(messageAttachment.getId());
                    messageAttachment.setFile(this.d.b(messageAttachment));
                    messageAttachment.setFileState(i);
                    arrayList2.add(messageAttachment);
                }
            }
        }
        cl0Var.E(arrayList);
        cl0Var.B(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(long j, cl0 cl0Var, ChatServiceMessage chatServiceMessage) {
        ChatDialog J = this.b.J(j);
        if (J == null) {
            return;
        }
        cl0Var.L(true);
        ChatUser l1 = this.b.l1(chatServiceMessage.author);
        if (this.a != null) {
            cl0Var.N(new zj1().a(this.a.getResources(), chatServiceMessage, J, l1));
        }
    }

    @Override // defpackage.cx
    public nv0 a(long j) {
        return new a(j);
    }
}
