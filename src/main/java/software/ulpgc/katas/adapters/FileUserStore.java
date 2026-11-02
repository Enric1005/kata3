package software.ulpgc.katas.adapters;

import software.ulpgc.katas.model.User;
import software.ulpgc.katas.ports.UserStore;

import javax.security.auth.kerberos.KeyTab;
import java.io.*;

public class FileUserStore implements UserStore {
    private final File root;

    public FileUserStore(File root) {
        this.root = root;
    }

    @Override
    public void store(User user) {
        checkFolderExists();
        try (OutputStream outputStream = new FileOutputStream(new File(root, user.name() + ".jpg"))) {
            try {
                outputStream.write(user.picture());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void checkFolderExists() {
        if (root.exists()) return;
        root.mkdirs();
    }
}
