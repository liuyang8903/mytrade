package defpackage;

import java.util.Arrays;
import java.util.Objects;
import net.metaquotes.channels.ChatUser;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class dl0 extends ChatUser {
    private int a;
    private a b;
    private int c;
    private int[] d;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        ADMIN,
        MODERATOR,
        WRITER,
        READER
    }

    public dl0() {
        super(0L, "", "", "", 0L);
        this.a = 2;
    }

    public int[] a() {
        return this.d;
    }

    public a b() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.a;
    }

    public void e(int[] iArr) {
        this.d = iArr;
    }

    @Override // net.metaquotes.channels.ChatUser
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            dl0 dl0Var = (dl0) obj;
            if (Objects.equals(this.avatar, dl0Var.avatar) && Long.valueOf(this.id).equals(Long.valueOf(dl0Var.id)) && Objects.equals(this.login, dl0Var.login) && Objects.equals(this.name, dl0Var.name) && Objects.equals(this.b, dl0Var.b) && Arrays.equals(this.d, dl0Var.d)) {
                return true;
            }
        }
        return false;
    }

    public void f(a aVar) {
        this.b = aVar;
    }

    public void g(int i) {
        this.c = i;
    }

    public void h(int i) {
        this.a = i;
    }

    @Override // net.metaquotes.channels.ChatUser
    public int hashCode() {
        return Objects.hash(this.avatar, Long.valueOf(this.id), this.login, this.name, this.b, Integer.valueOf(Arrays.hashCode(this.d)));
    }

    public String toString() {
        return "EntityChatUser{id=" + this.id + ", name='" + this.name + "', viewType=" + this.a + ", role=" + this.b + ", usersCount=" + this.c + ", permissions=" + Arrays.toString(this.d) + '}';
    }

    public dl0(ChatUser chatUser) {
        super(chatUser.id, chatUser.login, chatUser.name, chatUser.avatar, chatUser.flags);
        this.a = 2;
    }
}
