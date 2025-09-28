// /app/client/layout.tsx

export default function ClientLayout({
    children,
  }: {
    children: React.ReactNode;
  }) {
    return (
      <div>
        {/* Tu peux ajouter ici un Header client, SideNav client, etc. */}
        <main>{children}</main>
      </div>
    );
  }
  